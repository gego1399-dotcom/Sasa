package Em;

import Gl.C0405b;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import vi.C5066c;

/* loaded from: classes.dex */
public final class S {

    /* renamed from: l, reason: collision with root package name */
    public static final char[] f4364l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final Pattern m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* renamed from: a, reason: collision with root package name */
    public final String f4365a;

    /* renamed from: b, reason: collision with root package name */
    public final Gl.t f4366b;

    /* renamed from: c, reason: collision with root package name */
    public String f4367c;

    /* renamed from: d, reason: collision with root package name */
    public Gl.s f4368d;

    /* renamed from: e, reason: collision with root package name */
    public final Gl.C f4369e = new Gl.C(0);

    /* renamed from: f, reason: collision with root package name */
    public final Gl.q f4370f;

    /* renamed from: g, reason: collision with root package name */
    public Gl.w f4371g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f4372h;

    /* renamed from: i, reason: collision with root package name */
    public final C5066c f4373i;

    /* renamed from: j, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f4374j;

    /* renamed from: k, reason: collision with root package name */
    public Gl.G f4375k;

    public S(String str, Gl.t tVar, String str2, Gl.r rVar, Gl.w wVar, boolean z5, boolean z6, boolean z10) {
        this.f4365a = str;
        this.f4366b = tVar;
        this.f4367c = str2;
        this.f4371g = wVar;
        this.f4372h = z5;
        if (rVar != null) {
            this.f4370f = rVar.r();
        } else {
            this.f4370f = new Gl.q(0);
        }
        if (z6) {
            this.f4374j = new io.sentry.internal.debugmeta.b(9);
        } else if (z10) {
            C5066c c5066c = new C5066c(5);
            this.f4373i = c5066c;
            c5066c.G(Gl.y.f5999f);
        }
    }

    public final void a(String str, String str2, boolean z5) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                Pattern pattern = Gl.w.f5991d;
                this.f4371g = androidx.room.I.f1(str2);
                return;
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException(Rh.C.p("Malformed content type: ", str2), e10);
            }
        }
        Gl.q qVar = this.f4370f;
        if (z5) {
            qVar.c(str, str2);
        } else {
            qVar.a(str, str2);
        }
    }

    public final void b(String name, String str, boolean z5) {
        String str2 = this.f4367c;
        if (str2 != null) {
            Gl.t tVar = this.f4366b;
            Gl.s g8 = tVar.g(str2);
            this.f4368d = g8;
            if (g8 == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + tVar + ", Relative: " + this.f4367c);
            }
            this.f4367c = null;
        }
        if (z5) {
            Gl.s sVar = this.f4368d;
            sVar.getClass();
            Intrinsics.d(name, "encodedName");
            if (sVar.f5978g == null) {
                sVar.f5978g = new ArrayList();
            }
            ArrayList arrayList = sVar.f5978g;
            Intrinsics.checkNotNull(arrayList);
            arrayList.add(C0405b.b(name, 0, 0, 211, " \"'<>#&="));
            ArrayList arrayList2 = sVar.f5978g;
            Intrinsics.checkNotNull(arrayList2);
            arrayList2.add(str != null ? C0405b.b(str, 0, 0, 211, " \"'<>#&=") : null);
            return;
        }
        Gl.s sVar2 = this.f4368d;
        sVar2.getClass();
        Intrinsics.d(name, "name");
        if (sVar2.f5978g == null) {
            sVar2.f5978g = new ArrayList();
        }
        ArrayList arrayList3 = sVar2.f5978g;
        Intrinsics.checkNotNull(arrayList3);
        arrayList3.add(C0405b.b(name, 0, 0, 219, " !\"#$&'(),/:;<=>?@[]\\^`{|}~"));
        ArrayList arrayList4 = sVar2.f5978g;
        Intrinsics.checkNotNull(arrayList4);
        arrayList4.add(str != null ? C0405b.b(str, 0, 0, 219, " !\"#$&'(),/:;<=>?@[]\\^`{|}~") : null);
    }
}
