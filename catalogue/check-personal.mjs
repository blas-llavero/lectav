// Verify the reviewed, isolated build inputs. No catalogue allowed.
import {readFileSync, readdirSync, lstatSync} from 'node:fs'
import {createHash} from 'node:crypto'
import assert from 'node:assert/strict'
const approved = {
  "personal/build.gradle.kts": "6e2d64aacace69134208e8a33f06fb35b2dde9d77c11a091b7b271e13e3159d1",
  "personal/settings.gradle.kts": "ee8f8945d683d155348e255794407b7412ea699abab5905912e21a550d7e671f",
  "personal/src/main/java/com/blasllavero/lectav/personal/Notebook.java": "cbeaabea82dd3a38262df220671f2b8737c2885cc369acbd34d8213f253a72aa",
  "personal/src/main/AndroidManifest.xml": "d024572beccf9ae8f471f271901da49817a1c1b5045b793ab75a3ab441df00b7"
}
function inspect(dir) {
  for (const name of readdirSync(dir)) {
    const path = dir + '/' + name
    const stat = lstatSync(path)
    assert(!stat.isSymbolicLink(), path)
    if (stat.isDirectory()) inspect(path)
    else {
      assert.equal(createHash('sha256').update(readFileSync(path)).digest('hex'), approved[path], path)
      delete approved[path]
    }
  }
}
inspect('personal')
assert.deepEqual(Object.keys(approved), [])
console.log('Reviewed Personal inputs only. No educational datasets.')
