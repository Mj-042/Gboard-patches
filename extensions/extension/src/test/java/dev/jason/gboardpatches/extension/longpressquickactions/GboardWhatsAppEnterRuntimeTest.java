package dev.jason.gboardpatches.extension.longpressquickactions;

import android.view.inputmethod.EditorInfo;

import org.junit.Assert;
import org.junit.Test;

// Extracted from GboardSamsung's GboardV419UnitTest (GPL-3.0) during the port;
// Samsung-only highlight assertions dropped.
public class GboardWhatsAppEnterRuntimeTest {
    @Test
    public void whatsAppEnterRewritesOnlySendActionAndPreservesSearch() {
        Assert.assertTrue(GboardWhatsAppEnterRuntime.isWhatsAppPackage("com.whatsapp"));
        Assert.assertTrue(GboardWhatsAppEnterRuntime.isWhatsAppPackage("com.whatsapp.w4b"));
        Assert.assertFalse(GboardWhatsAppEnterRuntime.isWhatsAppPackage("com.google.android.youtube"));

        int sendOpts = EditorInfo.IME_ACTION_SEND | EditorInfo.IME_FLAG_NO_EXTRACT_UI;
        int rewritten = GboardWhatsAppEnterRuntime.rewriteImeOptions(sendOpts);
        Assert.assertEquals(EditorInfo.IME_ACTION_NONE, rewritten & EditorInfo.IME_MASK_ACTION);
        Assert.assertNotEquals(0, rewritten & EditorInfo.IME_FLAG_NO_ENTER_ACTION);
        Assert.assertNotEquals(0, rewritten & EditorInfo.IME_FLAG_NO_EXTRACT_UI);

        int searchOpts = EditorInfo.IME_ACTION_SEARCH;
        Assert.assertEquals(searchOpts, GboardWhatsAppEnterRuntime.rewriteImeOptions(searchOpts));
    }

    @Test
    public void whatsAppEnterDefaultsOff() {
        Assert.assertFalse(GboardLongPressQuickActionsSettings.DEFAULT_WHATSAPP_ENTER_KEY);
    }
}
