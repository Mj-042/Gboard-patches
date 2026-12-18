package dev.jason.gboardpatches.patches.gboard.features.textshortcuts

import dev.jason.gboardpatches.patches.gboard.shared.GboardSoftKeyFamilyFeature
import dev.jason.gboardpatches.patches.gboard.shared.gboardSoftKeyFamilyFeaturePatch

// Authored for this port: in GboardSamsung the candidate-chip host discovery
// piggybacked on the Toolbar Round Chips soft-key hook (order 910). That
// feature is not part of this port, so Text Shortcuts gets its own soft-key
// family entry at the same order calling the same runtime method.
internal val gboardTextShortcutsSoftKeyPatch = gboardSoftKeyFamilyFeaturePatch(
    description = "Discovers the Text Shortcuts candidate-chip host after SoftKeyView bind.",
    feature = GboardSoftKeyFamilyFeature.TEXT_SHORTCUTS,
)
