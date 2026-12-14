package I1;

import android.content.ClipData;
import android.content.Context;
import android.graphics.fonts.Font;
import android.media.MediaRecorder;
import android.media.metrics.TrackChangeEvent;
import android.view.ContentInfo;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class d {
    public static /* synthetic */ Font.Builder a(Font font) {
        return new Font.Builder(font);
    }

    public static /* synthetic */ MediaRecorder b(Context context) {
        return new MediaRecorder(context);
    }

    public static /* synthetic */ TrackChangeEvent.Builder c(int i10) {
        return new TrackChangeEvent.Builder(i10);
    }

    public static /* synthetic */ ContentInfo.Builder d(ClipData clipData, int i10) {
        return new ContentInfo.Builder(clipData, i10);
    }
}
