# Index to first exercise: device check for build 571

**Pending on physical hardware.** [Build 571](https://github.com/blas-llavero/lectav/actions/runs/49675711005) uses [this application source](https://github.com/blas-llavero/lectav/blob/f467d0e66552f57b10007d11db54e043458ca6c0/app/src/main/java/com/blasllavero/lectav/AutomaticCourseScreen.kt#L362-L400). Its signing certificate differs from [570](https://github.com/blas-llavero/lectav/actions/runs/49531534492). Use a spare device without saved courses. Never uninstall or clear an existing installation for this check.

1. With authorized access and sufficient included usage, choose a fresh fictional course in automatic mode, e.g. one unit on fractions. Select only theory and exercises. Observe the first session; do not generate a whole course just to test it. If access or quota is unavailable, mark the check blocked.
2. Watch the status line. Catalan examples below are transient, not mandatory screenshots. An index PDF alone does not establish that the term plan was saved.
   - `Desant sessions del trimestre:` → `Índex i sessions desats:` indicates the plan save returned. If the warning begins `El PDF de l'índex s'ha exportat, però no s'han pogut desar les sessions`, record a plan-save failure rather than a document-generation failure.
   - `Consultant ChatGPT:` identifies a request, not a saved PDF. `Convertint a PDF:` is not proof of success either. Look for `PDF desat i verificat:` for theory and then a request for exercises without another Play.
3. Pause after the first exercise PDF is saved. **Pass** only if both PDFs reopen for that same session and the transition was automatic. If a later session started first, record the actual ordering. Never infer a cause from a zero count alone.

Record: build / Android version / last stage (omit course and personal details) / pending count / theory reopened yes-no / exercises reopened yes-no / extra Play needed yes-no. Do not share account data, raw error details, or course files.

The later title and voice notices in `58e211f` and `fa54b2a` are **not** in 571. Their absence is not a failure of this check.
