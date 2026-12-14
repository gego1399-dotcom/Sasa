package yk;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import wk.AbstractC5122a;

/* loaded from: classes4.dex */
public final class f extends AbstractC5122a {

    /* renamed from: g, reason: collision with root package name */
    public static final f f58555g;

    /* renamed from: h, reason: collision with root package name */
    public static final f f58556h;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f58557f;

    static {
        f fVar = new f(new int[]{1, 8, 0}, false);
        f58555g = fVar;
        int i10 = fVar.f57086c;
        int i11 = fVar.f57085b;
        f58556h = (i11 == 1 && i10 == 9) ? new f(new int[]{2, 0, 0}, false) : new f(new int[]{i11, i10 + 1, 0}, false);
        new f(new int[0], false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int[] versionArray, boolean z5) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        Intrinsics.d(versionArray, "versionArray");
        this.f58557f = z5;
    }

    public final boolean b(f metadataVersionFromLanguageVersion) {
        Intrinsics.d(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        f fVar = f58555g;
        int i10 = this.f57086c;
        int i11 = this.f57085b;
        if (i11 == 2 && i10 == 0 && fVar.f57085b == 1 && fVar.f57086c == 8) {
            return true;
        }
        if (!this.f58557f) {
            fVar = f58556h;
        }
        int i12 = fVar.f57085b;
        int i13 = metadataVersionFromLanguageVersion.f57085b;
        if (i12 > i13 || (i12 >= i13 && fVar.f57086c > metadataVersionFromLanguageVersion.f57086c)) {
            metadataVersionFromLanguageVersion = fVar;
        }
        boolean z5 = false;
        if ((i11 == 1 && i10 == 0) || i11 == 0) {
            return false;
        }
        int i14 = metadataVersionFromLanguageVersion.f57085b;
        if (i11 > i14 || (i11 >= i14 && i10 > metadataVersionFromLanguageVersion.f57086c)) {
            z5 = true;
        }
        return !z5;
    }
}
