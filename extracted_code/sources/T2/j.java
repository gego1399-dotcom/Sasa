package T2;

import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import java.util.HashSet;
import java.util.Iterator;
import md.D;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f15544a;

    /* renamed from: b, reason: collision with root package name */
    public final i f15545b;

    /* renamed from: c, reason: collision with root package name */
    public LoudnessCodecController f15546c;

    public j() {
        i iVar = i.f15542a;
        this.f15544a = new HashSet();
        this.f15545b = iVar;
    }

    public final void a(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController = this.f15546c;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            P4.y.x(this.f15544a.add(mediaCodec));
        }
    }

    public final void b() {
        this.f15544a.clear();
        LoudnessCodecController loudnessCodecController = this.f15546c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    public final void c(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!this.f15544a.remove(mediaCodec) || (loudnessCodecController = this.f15546c) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    public final void d(int i10) {
        LoudnessCodecController loudnessCodecController = this.f15546c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.f15546c = null;
        }
        LoudnessCodecController create = LoudnessCodecController.create(i10, D.f51784a, new h(this));
        this.f15546c = create;
        Iterator it = this.f15544a.iterator();
        while (it.hasNext()) {
            if (!create.addMediaCodec((MediaCodec) it.next())) {
                it.remove();
            }
        }
    }
}
