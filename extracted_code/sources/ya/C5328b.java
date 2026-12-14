package ya;

import com.facebook.AccessToken;
import dc.C2936u;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import nc.C4421w;

/* renamed from: ya.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5328b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2936u f58391a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccessToken f58392b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f58393c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashSet f58394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashSet f58395e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashSet f58396f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C5329c f58397g;

    public /* synthetic */ C5328b(C2936u c2936u, AccessToken accessToken, AtomicBoolean atomicBoolean, HashSet hashSet, HashSet hashSet2, HashSet hashSet3, C5329c c5329c) {
        this.f58391a = c2936u;
        this.f58392b = accessToken;
        this.f58393c = atomicBoolean;
        this.f58394d = hashSet;
        this.f58395e = hashSet2;
        this.f58396f = hashSet3;
        this.f58397g = c5329c;
    }

    public final void a(x it) {
        boolean z5;
        long j10;
        Date date;
        C4421w c4421w;
        Date date2;
        AccessToken accessToken = this.f58392b;
        AtomicBoolean atomicBoolean = this.f58393c;
        AtomicBoolean atomicBoolean2 = this.f58397g.f58403d;
        Intrinsics.d(it, "it");
        C2936u c2936u = this.f58391a;
        String str = (String) c2936u.f42265c;
        int i10 = c2936u.f42263a;
        Long l10 = (Long) c2936u.f42267e;
        String str2 = (String) c2936u.f42266d;
        try {
            C4421w c4421w2 = C5329c.f58398f;
            if (c4421w2.a().f58402c != null) {
                try {
                    AccessToken accessToken2 = c4421w2.a().f58402c;
                    if ((accessToken2 == null ? null : accessToken2.f26720i) == accessToken.f26720i) {
                        if (!atomicBoolean.get() && str == null && i10 == 0) {
                            atomicBoolean2.set(false);
                            return;
                        }
                        Date date3 = accessToken.f26712a;
                        if (c2936u.f42263a != 0) {
                            date = new Date(c2936u.f42263a * 1000);
                            j10 = 1000;
                        } else {
                            if (c2936u.f42264b != 0) {
                                j10 = 1000;
                                date3 = new Date((c2936u.f42264b * 1000) + new Date().getTime());
                            } else {
                                j10 = 1000;
                            }
                            date = date3;
                        }
                        if (str == null) {
                            str = accessToken.f26716e;
                        }
                        String str3 = str;
                        String str4 = accessToken.f26719h;
                        String str5 = accessToken.f26720i;
                        Collection collection = atomicBoolean.get() ? this.f58394d : accessToken.f26713b;
                        Collection collection2 = atomicBoolean.get() ? this.f58395e : accessToken.f26714c;
                        Collection collection3 = atomicBoolean.get() ? this.f58396f : accessToken.f26715d;
                        EnumC5330d enumC5330d = accessToken.f26717f;
                        Date date4 = new Date();
                        if (l10 != null) {
                            long longValue = l10.longValue();
                            c4421w = c4421w2;
                            date2 = new Date(longValue * j10);
                        } else {
                            c4421w = c4421w2;
                            date2 = accessToken.f26721j;
                        }
                        Date date5 = date2;
                        if (str2 == null) {
                            str2 = accessToken.f26722k;
                        }
                        c4421w.a().c(new AccessToken(str3, str4, str5, collection, collection2, collection3, enumC5330d, date, date4, date5, str2), true);
                        atomicBoolean2.set(false);
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z5 = false;
                    atomicBoolean2.set(z5);
                    throw th;
                }
            }
            atomicBoolean2.set(false);
        } catch (Throwable th3) {
            th = th3;
            z5 = false;
        }
    }
}
