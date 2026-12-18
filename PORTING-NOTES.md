# Combined Gboard patches — porting notes

This tree is jasonwu1994/Gboard-patches (upstream, GPL-3.0) with the 9
GboardSamsung-exclusive features ported from vortexnode/GboardSamsung
(GPL-3.0, itself a fork of upstream):

- Liquid Glass Keys, Key Press Visual Effects, Custom Key Press Sounds
- Autofill Toolbar Button, Disable GIFs & Stickers, WhatsApp Enter Key
- Samsung Spacebar Gestures, Text Shortcuts, Typing Statistics & Typo Analyze

Ported code keeps its original structure; shared files were hand-merged.
Adaptations vs GboardSamsung: Samsung-only settings chrome
(GboardNewSettingsHighlight / What's New) is not ported, so highlight-dot
calls were excised; settings strings were converted from Samsung's
single-file multi-locale authority to upstream's per-locale files
(locales without an upstream directory fall back to English).

bin0culars patches are NOT included here; they remain a separate Morphe
source to apply alongside this bundle, as in the 18.8.4 build.

License: GPL-3.0 (see LICENSE/NOTICE). Not affiliated with Google,
Samsung, or the Morphe project.

Adaptations in the input group: Cursor Magnifier and Shift Case Cycling
are not among the 9 ported features, so their call sites in the spacebar
gesture runtime were stripped (cursor overlay remains; magnifier popup and
shift-case check do not). Text Shortcuts got its own soft-key patch
(order 910) instead of piggybacking on Toolbar Round Chips. Typing Stats
touch observer runs through the ported key-effects window callback
(exactly one call site). Text Shortcuts backup restore uses upstream
per-key replace semantics (Samsung merge-union not ported); Typing Stats
has no backup module, as in Samsung. Samsung Spacebar Gestures resource
cleanup removes the native free-cursor trigger: with Cursor Trackpad also
selected, long-press spacebar gives the Samsung 2D cursor (documented in
the patch description).
