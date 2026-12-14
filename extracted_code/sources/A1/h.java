package A1;

import android.view.ViewGroup;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public int f419a;

    /* renamed from: b, reason: collision with root package name */
    public final k f420b;

    /* renamed from: c, reason: collision with root package name */
    public final j f421c;

    /* renamed from: d, reason: collision with root package name */
    public final i f422d;

    /* renamed from: e, reason: collision with root package name */
    public final l f423e;

    /* renamed from: f, reason: collision with root package name */
    public HashMap f424f;

    public h() {
        k kVar = new k();
        kVar.f487a = 0;
        kVar.f488b = 0;
        kVar.f489c = 1.0f;
        kVar.f490d = Float.NaN;
        this.f420b = kVar;
        j jVar = new j();
        jVar.f483a = -1;
        jVar.f484b = -1;
        jVar.f485c = Float.NaN;
        jVar.f486d = Float.NaN;
        this.f421c = jVar;
        i iVar = new i();
        iVar.f452a = false;
        iVar.f456d = -1;
        iVar.f458e = -1;
        iVar.f460f = -1.0f;
        iVar.f462g = -1;
        iVar.f464h = -1;
        iVar.f466i = -1;
        iVar.f468j = -1;
        iVar.f469k = -1;
        iVar.f470l = -1;
        iVar.m = -1;
        iVar.n = -1;
        iVar.f471o = -1;
        iVar.f472p = -1;
        iVar.f473q = -1;
        iVar.f474r = -1;
        iVar.f475s = -1;
        iVar.f476t = 0.5f;
        iVar.u = 0.5f;
        iVar.f477v = null;
        iVar.f478w = -1;
        iVar.f479x = 0;
        iVar.f480y = BitmapDescriptorFactory.HUE_RED;
        iVar.f481z = -1;
        iVar.f426A = -1;
        iVar.f427B = -1;
        iVar.f428C = -1;
        iVar.f429D = -1;
        iVar.f430E = -1;
        iVar.f431F = -1;
        iVar.f432G = -1;
        iVar.f433H = -1;
        iVar.f434I = -1;
        iVar.f435J = -1;
        iVar.f436K = -1;
        iVar.f437L = -1;
        iVar.f438M = -1;
        iVar.f439N = -1;
        iVar.f440O = -1.0f;
        iVar.f441P = -1.0f;
        iVar.f442Q = 0;
        iVar.f443R = 0;
        iVar.f444S = 0;
        iVar.f445T = 0;
        iVar.f446U = -1;
        iVar.f447V = -1;
        iVar.f448W = -1;
        iVar.f449X = -1;
        iVar.f450Y = 1.0f;
        iVar.f451Z = 1.0f;
        iVar.f453a0 = -1;
        iVar.b0 = 0;
        iVar.c0 = -1;
        iVar.f463g0 = false;
        iVar.f465h0 = false;
        iVar.f467i0 = true;
        this.f422d = iVar;
        l lVar = new l();
        lVar.f491a = BitmapDescriptorFactory.HUE_RED;
        lVar.f492b = BitmapDescriptorFactory.HUE_RED;
        lVar.f493c = BitmapDescriptorFactory.HUE_RED;
        lVar.f494d = 1.0f;
        lVar.f495e = 1.0f;
        lVar.f496f = Float.NaN;
        lVar.f497g = Float.NaN;
        lVar.f498h = BitmapDescriptorFactory.HUE_RED;
        lVar.f499i = BitmapDescriptorFactory.HUE_RED;
        lVar.f500j = BitmapDescriptorFactory.HUE_RED;
        lVar.f501k = false;
        lVar.f502l = BitmapDescriptorFactory.HUE_RED;
        this.f423e = lVar;
        this.f424f = new HashMap();
    }

    public final void a(d dVar) {
        i iVar = this.f422d;
        dVar.f376d = iVar.f462g;
        dVar.f378e = iVar.f464h;
        dVar.f380f = iVar.f466i;
        dVar.f382g = iVar.f468j;
        dVar.f384h = iVar.f469k;
        dVar.f386i = iVar.f470l;
        dVar.f388j = iVar.m;
        dVar.f390k = iVar.n;
        dVar.f392l = iVar.f471o;
        dVar.f394p = iVar.f472p;
        dVar.f395q = iVar.f473q;
        dVar.f396r = iVar.f474r;
        dVar.f397s = iVar.f475s;
        ((ViewGroup.MarginLayoutParams) dVar).leftMargin = iVar.f428C;
        ((ViewGroup.MarginLayoutParams) dVar).rightMargin = iVar.f429D;
        ((ViewGroup.MarginLayoutParams) dVar).topMargin = iVar.f430E;
        ((ViewGroup.MarginLayoutParams) dVar).bottomMargin = iVar.f431F;
        dVar.f401x = iVar.f439N;
        dVar.f402y = iVar.f438M;
        dVar.u = iVar.f435J;
        dVar.f400w = iVar.f437L;
        dVar.f403z = iVar.f476t;
        dVar.f346A = iVar.u;
        dVar.m = iVar.f478w;
        dVar.n = iVar.f479x;
        dVar.f393o = iVar.f480y;
        dVar.f347B = iVar.f477v;
        dVar.f361P = iVar.f481z;
        dVar.f362Q = iVar.f426A;
        dVar.f350E = iVar.f440O;
        dVar.f349D = iVar.f441P;
        dVar.f352G = iVar.f443R;
        dVar.f351F = iVar.f442Q;
        dVar.f364S = iVar.f463g0;
        dVar.f365T = iVar.f465h0;
        dVar.f353H = iVar.f444S;
        dVar.f354I = iVar.f445T;
        dVar.f357L = iVar.f446U;
        dVar.f358M = iVar.f447V;
        dVar.f355J = iVar.f448W;
        dVar.f356K = iVar.f449X;
        dVar.f359N = iVar.f450Y;
        dVar.f360O = iVar.f451Z;
        dVar.f363R = iVar.f427B;
        dVar.f375c = iVar.f460f;
        dVar.f372a = iVar.f456d;
        dVar.f374b = iVar.f458e;
        ((ViewGroup.MarginLayoutParams) dVar).width = iVar.f454b;
        ((ViewGroup.MarginLayoutParams) dVar).height = iVar.f455c;
        String str = iVar.f461f0;
        if (str != null) {
            dVar.f366U = str;
        }
        dVar.setMarginStart(iVar.f433H);
        dVar.setMarginEnd(iVar.f432G);
        dVar.a();
    }

    public final Object clone() {
        h hVar = new h();
        i iVar = hVar.f422d;
        iVar.getClass();
        i iVar2 = this.f422d;
        iVar.f452a = iVar2.f452a;
        iVar.f454b = iVar2.f454b;
        iVar.f455c = iVar2.f455c;
        iVar.f456d = iVar2.f456d;
        iVar.f458e = iVar2.f458e;
        iVar.f460f = iVar2.f460f;
        iVar.f462g = iVar2.f462g;
        iVar.f464h = iVar2.f464h;
        iVar.f466i = iVar2.f466i;
        iVar.f468j = iVar2.f468j;
        iVar.f469k = iVar2.f469k;
        iVar.f470l = iVar2.f470l;
        iVar.m = iVar2.m;
        iVar.n = iVar2.n;
        iVar.f471o = iVar2.f471o;
        iVar.f472p = iVar2.f472p;
        iVar.f473q = iVar2.f473q;
        iVar.f474r = iVar2.f474r;
        iVar.f475s = iVar2.f475s;
        iVar.f476t = iVar2.f476t;
        iVar.u = iVar2.u;
        iVar.f477v = iVar2.f477v;
        iVar.f478w = iVar2.f478w;
        iVar.f479x = iVar2.f479x;
        iVar.f480y = iVar2.f480y;
        iVar.f481z = iVar2.f481z;
        iVar.f426A = iVar2.f426A;
        iVar.f427B = iVar2.f427B;
        iVar.f428C = iVar2.f428C;
        iVar.f429D = iVar2.f429D;
        iVar.f430E = iVar2.f430E;
        iVar.f431F = iVar2.f431F;
        iVar.f432G = iVar2.f432G;
        iVar.f433H = iVar2.f433H;
        iVar.f434I = iVar2.f434I;
        iVar.f435J = iVar2.f435J;
        iVar.f436K = iVar2.f436K;
        iVar.f437L = iVar2.f437L;
        iVar.f438M = iVar2.f438M;
        iVar.f439N = iVar2.f439N;
        iVar.f440O = iVar2.f440O;
        iVar.f441P = iVar2.f441P;
        iVar.f442Q = iVar2.f442Q;
        iVar.f443R = iVar2.f443R;
        iVar.f444S = iVar2.f444S;
        iVar.f445T = iVar2.f445T;
        iVar.f446U = iVar2.f446U;
        iVar.f447V = iVar2.f447V;
        iVar.f448W = iVar2.f448W;
        iVar.f449X = iVar2.f449X;
        iVar.f450Y = iVar2.f450Y;
        iVar.f451Z = iVar2.f451Z;
        iVar.f453a0 = iVar2.f453a0;
        iVar.b0 = iVar2.b0;
        iVar.c0 = iVar2.c0;
        iVar.f461f0 = iVar2.f461f0;
        int[] iArr = iVar2.f457d0;
        if (iArr != null) {
            iVar.f457d0 = Arrays.copyOf(iArr, iArr.length);
        } else {
            iVar.f457d0 = null;
        }
        iVar.f459e0 = iVar2.f459e0;
        iVar.f463g0 = iVar2.f463g0;
        iVar.f465h0 = iVar2.f465h0;
        iVar.f467i0 = iVar2.f467i0;
        j jVar = hVar.f421c;
        jVar.getClass();
        j jVar2 = this.f421c;
        jVar2.getClass();
        jVar.f483a = jVar2.f483a;
        jVar.f484b = jVar2.f484b;
        jVar.f486d = jVar2.f486d;
        jVar.f485c = jVar2.f485c;
        k kVar = this.f420b;
        int i10 = kVar.f487a;
        k kVar2 = hVar.f420b;
        kVar2.f487a = i10;
        kVar2.f489c = kVar.f489c;
        kVar2.f490d = kVar.f490d;
        kVar2.f488b = kVar.f488b;
        l lVar = hVar.f423e;
        lVar.getClass();
        l lVar2 = this.f423e;
        lVar2.getClass();
        lVar.f491a = lVar2.f491a;
        lVar.f492b = lVar2.f492b;
        lVar.f493c = lVar2.f493c;
        lVar.f494d = lVar2.f494d;
        lVar.f495e = lVar2.f495e;
        lVar.f496f = lVar2.f496f;
        lVar.f497g = lVar2.f497g;
        lVar.f498h = lVar2.f498h;
        lVar.f499i = lVar2.f499i;
        lVar.f500j = lVar2.f500j;
        lVar.f501k = lVar2.f501k;
        lVar.f502l = lVar2.f502l;
        hVar.f419a = this.f419a;
        return hVar;
    }
}
