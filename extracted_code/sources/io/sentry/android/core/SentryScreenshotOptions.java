package io.sentry.android.core;

import io.sentry.m1;

/* loaded from: classes.dex */
public final class SentryScreenshotOptions extends m1 {
    @Override // io.sentry.m1
    public final void setMaskAllImages(boolean z5) {
        super.setMaskAllImages(z5);
        if (z5) {
            addMaskViewClass(m1.WEB_VIEW_CLASS_NAME);
            addMaskViewClass(m1.VIDEO_VIEW_CLASS_NAME);
            addMaskViewClass(m1.CAMERAX_PREVIEW_VIEW_CLASS_NAME);
            addMaskViewClass(m1.ANDROIDX_MEDIA_VIEW_CLASS_NAME);
            addMaskViewClass(m1.EXOPLAYER_CLASS_NAME);
            addMaskViewClass(m1.EXOPLAYER_STYLED_CLASS_NAME);
            return;
        }
        getMaskViewClasses().remove(m1.WEB_VIEW_CLASS_NAME);
        getMaskViewClasses().remove(m1.VIDEO_VIEW_CLASS_NAME);
        getMaskViewClasses().remove(m1.CAMERAX_PREVIEW_VIEW_CLASS_NAME);
        getMaskViewClasses().remove(m1.ANDROIDX_MEDIA_VIEW_CLASS_NAME);
        getMaskViewClasses().remove(m1.EXOPLAYER_CLASS_NAME);
        getMaskViewClasses().remove(m1.EXOPLAYER_STYLED_CLASS_NAME);
    }

    @Override // io.sentry.m1
    public final void trackCustomMasking() {
    }
}
