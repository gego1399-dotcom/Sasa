package kg;

import M2.u;
import android.media.AudioDeviceInfo;

/* renamed from: kg.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4044d {

    /* renamed from: a, reason: collision with root package name */
    public final String f50684a;

    /* renamed from: b, reason: collision with root package name */
    public final int f50685b;

    /* renamed from: c, reason: collision with root package name */
    public final int f50686c;

    /* renamed from: d, reason: collision with root package name */
    public final AudioDeviceInfo f50687d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f50688e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f50689f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f50690g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f50691h;

    /* renamed from: i, reason: collision with root package name */
    public final u f50692i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f50693j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f50694k;

    /* renamed from: l, reason: collision with root package name */
    public final int f50695l;
    public final boolean m;
    public final int n;

    /* renamed from: o, reason: collision with root package name */
    public final Integer f50696o;

    /* renamed from: p, reason: collision with root package name */
    public final int f50697p;

    /* renamed from: q, reason: collision with root package name */
    public final EnumC4042b f50698q;

    /* renamed from: r, reason: collision with root package name */
    public final EnumC4041a f50699r;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C4044d(String str, String str2, int i10, int i11, int i12, AudioDeviceInfo audioDeviceInfo, boolean z5, boolean z6, boolean z10, boolean z11, u uVar, boolean z12, boolean z13, int i13, boolean z14, int i14, int i15, Integer num) {
        EnumC4041a enumC4041a;
        this.f50684a = str;
        this.f50685b = i10;
        this.f50686c = i11;
        this.f50687d = audioDeviceInfo;
        this.f50688e = z5;
        this.f50689f = z6;
        this.f50690g = z10;
        this.f50691h = z11;
        this.f50692i = uVar;
        this.f50693j = z12;
        this.f50694k = z13;
        this.f50695l = i13;
        this.m = z14;
        this.n = i14;
        this.f50696o = num;
        i12 = 1 >= i12 ? 1 : i12;
        this.f50697p = 2 <= i12 ? 2 : i12;
        this.f50698q = i15 != 0 ? i15 != 1 ? i15 != 2 ? EnumC4042b.f50675b : EnumC4042b.f50676c : EnumC4042b.f50675b : EnumC4042b.f50674a;
        switch (str2.hashCode()) {
            case -1425339046:
                if (str2.equals("aacEld")) {
                    enumC4041a = EnumC4041a.f50665b;
                    break;
                }
                enumC4041a = EnumC4041a.f50664a;
                break;
            case -422529531:
                if (str2.equals("pcm16bits")) {
                    enumC4041a = EnumC4041a.f50670g;
                    break;
                }
                enumC4041a = EnumC4041a.f50664a;
                break;
            case 117484:
                if (str2.equals("wav")) {
                    enumC4041a = EnumC4041a.f50672i;
                    break;
                }
                enumC4041a = EnumC4041a.f50664a;
                break;
            case 3145576:
                if (str2.equals("flac")) {
                    enumC4041a = EnumC4041a.f50669f;
                    break;
                }
                enumC4041a = EnumC4041a.f50664a;
                break;
            case 3418175:
                if (str2.equals("opus")) {
                    enumC4041a = EnumC4041a.f50671h;
                    break;
                }
                enumC4041a = EnumC4041a.f50664a;
                break;
            case 92568736:
                if (str2.equals("aacHe")) {
                    enumC4041a = EnumC4041a.f50666c;
                    break;
                }
                enumC4041a = EnumC4041a.f50664a;
                break;
            case 92568858:
                if (str2.equals("aacLc")) {
                    enumC4041a = EnumC4041a.f50664a;
                    break;
                }
                enumC4041a = EnumC4041a.f50664a;
                break;
            case 92940826:
                if (str2.equals("amrNb")) {
                    enumC4041a = EnumC4041a.f50667d;
                    break;
                }
                enumC4041a = EnumC4041a.f50664a;
                break;
            case 92941105:
                if (str2.equals("amrWb")) {
                    enumC4041a = EnumC4041a.f50668e;
                    break;
                }
                enumC4041a = EnumC4041a.f50664a;
                break;
            default:
                enumC4041a = EnumC4041a.f50664a;
                break;
        }
        this.f50699r = enumC4041a;
    }
}
