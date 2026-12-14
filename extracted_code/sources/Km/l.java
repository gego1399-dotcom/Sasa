package Km;

import android.media.SoundPool;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final SoundPool f9382a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f9383b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f9384c;

    public l(SoundPool soundPool) {
        Intrinsics.d(soundPool, "soundPool");
        this.f9382a = soundPool;
        Map synchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.c(synchronizedMap, "synchronizedMap(...)");
        this.f9383b = synchronizedMap;
        Map synchronizedMap2 = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.c(synchronizedMap2, "synchronizedMap(...)");
        this.f9384c = synchronizedMap2;
    }

    public final void a() {
        this.f9382a.release();
        this.f9383b.clear();
        this.f9384c.clear();
    }

    public final SoundPool b() {
        return this.f9382a;
    }
}
