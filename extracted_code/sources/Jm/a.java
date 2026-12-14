package Jm;

import android.media.AudioAttributes;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8626a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8627b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8628c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8629d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8630e;

    /* renamed from: f, reason: collision with root package name */
    public final int f8631f;

    public a(boolean z5, boolean z6, int i10, int i11, int i12, int i13) {
        this.f8626a = z5;
        this.f8627b = z6;
        this.f8628c = i10;
        this.f8629d = i11;
        this.f8630e = i12;
        this.f8631f = i13;
    }

    public static a b(a aVar) {
        boolean z5 = aVar.f8626a;
        boolean z6 = aVar.f8627b;
        int i10 = aVar.f8628c;
        int i11 = aVar.f8629d;
        int i12 = aVar.f8630e;
        int i13 = aVar.f8631f;
        aVar.getClass();
        return new a(z5, z6, i10, i11, i12, i13);
    }

    public final AudioAttributes a() {
        AudioAttributes build = new AudioAttributes.Builder().setUsage(this.f8629d).setContentType(this.f8628c).build();
        Intrinsics.c(build, "build(...)");
        return build;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f8626a == aVar.f8626a && this.f8627b == aVar.f8627b && this.f8628c == aVar.f8628c && this.f8629d == aVar.f8629d && this.f8630e == aVar.f8630e && this.f8631f == aVar.f8631f;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f8626a), Boolean.valueOf(this.f8627b), Integer.valueOf(this.f8628c), Integer.valueOf(this.f8629d), Integer.valueOf(this.f8630e), Integer.valueOf(this.f8631f));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AudioContextAndroid(isSpeakerphoneOn=");
        sb2.append(this.f8626a);
        sb2.append(", stayAwake=");
        sb2.append(this.f8627b);
        sb2.append(", contentType=");
        sb2.append(this.f8628c);
        sb2.append(", usageType=");
        sb2.append(this.f8629d);
        sb2.append(", audioFocus=");
        sb2.append(this.f8630e);
        sb2.append(", audioMode=");
        return j0.f.j(sb2, this.f8631f, ')');
    }
}
