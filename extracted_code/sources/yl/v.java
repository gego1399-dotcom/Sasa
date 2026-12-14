package yl;

import j6.C3927b;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import q8.AbstractC4648a;
import r3.AbstractC4694c;
import vl.InterfaceC5072a;
import wl.AbstractC5155i0;
import wl.C5137J;
import xl.AbstractC5231E;
import xl.AbstractC5236d;
import xl.C5227A;

/* loaded from: classes4.dex */
public class v extends AbstractC5356b {

    /* renamed from: f, reason: collision with root package name */
    public final C5227A f58634f;

    /* renamed from: g, reason: collision with root package name */
    public final SerialDescriptor f58635g;

    /* renamed from: h, reason: collision with root package name */
    public int f58636h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f58637i;

    public /* synthetic */ v(AbstractC5236d abstractC5236d, C5227A c5227a, String str, int i10) {
        this(abstractC5236d, c5227a, (i10 & 4) != 0 ? null : str, (SerialDescriptor) null);
    }

    @Override // yl.AbstractC5356b, kotlinx.serialization.encoding.Decoder
    public final boolean D() {
        return !this.f58637i && super.D();
    }

    @Override // yl.AbstractC5356b
    public String R(SerialDescriptor descriptor, int i10) {
        Object obj;
        Intrinsics.d(descriptor, "descriptor");
        AbstractC5236d abstractC5236d = this.f58601c;
        s.f(descriptor, abstractC5236d);
        String e10 = descriptor.e(i10);
        if (this.f58603e.f57811j && !T().f57771a.keySet().contains(e10)) {
            Intrinsics.d(abstractC5236d, "<this>");
            Oa.b e11 = AbstractC4648a.e(abstractC5236d);
            C3927b c3927b = new C3927b(22, descriptor, abstractC5236d);
            e11.getClass();
            t tVar = s.f58631a;
            Object a2 = e11.a(descriptor, tVar);
            if (a2 == null) {
                a2 = c3927b.invoke();
                ConcurrentHashMap concurrentHashMap = e11.f11264a;
                Object obj2 = concurrentHashMap.get(descriptor);
                if (obj2 == null) {
                    obj2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(descriptor, obj2);
                }
                ((Map) obj2).put(tVar, a2);
            }
            Map map = (Map) a2;
            Iterator it = T().f57771a.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                Integer num = (Integer) map.get((String) obj);
                if (num != null && num.intValue() == i10) {
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
        }
        return e10;
    }

    @Override // yl.AbstractC5356b
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public C5227A T() {
        return this.f58634f;
    }

    public final boolean Z(SerialDescriptor serialDescriptor, int i10) {
        boolean z5 = (this.f58601c.f57786a.f57806e || serialDescriptor.i(i10) || !serialDescriptor.g(i10).b()) ? false : true;
        this.f58637i = z5;
        return z5;
    }

    @Override // yl.AbstractC5356b, kotlinx.serialization.encoding.Decoder
    public final InterfaceC5072a a(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        SerialDescriptor serialDescriptor = this.f58635g;
        if (descriptor != serialDescriptor) {
            return super.a(descriptor);
        }
        xl.n q5 = q();
        String h6 = serialDescriptor.h();
        if (q5 instanceof C5227A) {
            String str = this.f58602d;
            return new v(this.f58601c, (C5227A) q5, str, serialDescriptor);
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        sb2.append(xVar.b(C5227A.class).v());
        sb2.append(", but had ");
        sb2.append(xVar.b(q5.getClass()).v());
        sb2.append(" as the serialized body of ");
        sb2.append(h6);
        sb2.append(" at element: ");
        sb2.append(V());
        throw AbstractC4694c.d(-1, q5.toString(), sb2.toString());
    }

    @Override // yl.AbstractC5356b, vl.InterfaceC5072a
    public void c(SerialDescriptor descriptor) {
        Set q5;
        Intrinsics.d(descriptor, "descriptor");
        AbstractC5236d abstractC5236d = this.f58601c;
        if (s.e(descriptor, abstractC5236d) || (descriptor.l() instanceof ul.d)) {
            return;
        }
        s.f(descriptor, abstractC5236d);
        if (this.f58603e.f57811j) {
            Set b7 = AbstractC5155i0.b(descriptor);
            Map map = (Map) abstractC5236d.f57788c.a(descriptor, s.f58631a);
            Set keySet = map != null ? map.keySet() : null;
            if (keySet == null) {
                keySet = kotlin.collections.u.f50854a;
            }
            q5 = kotlin.collections.G.q(b7, keySet);
        } else {
            q5 = AbstractC5155i0.b(descriptor);
        }
        for (String str : T().f57771a.keySet()) {
            if (!q5.contains(str) && !Intrinsics.areEqual(str, this.f58602d)) {
                StringBuilder v10 = Rh.C.v("Encountered an unknown key '", str, "' at element: ");
                v10.append(V());
                v10.append("\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: ");
                v10.append((Object) AbstractC4694c.i(T().toString(), -1));
                throw AbstractC4694c.e(-1, v10.toString());
            }
        }
    }

    @Override // vl.InterfaceC5072a
    public int l(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        while (this.f58636h < descriptor.d()) {
            int i10 = this.f58636h;
            this.f58636h = i10 + 1;
            String S6 = S(descriptor, i10);
            int i11 = this.f58636h - 1;
            this.f58637i = false;
            if (T().containsKey(S6) || Z(descriptor, i11)) {
                if (this.f58603e.f57808g) {
                    boolean i12 = descriptor.i(i11);
                    SerialDescriptor g8 = descriptor.g(i11);
                    if (!i12 || g8.b() || !(((xl.n) T().get(S6)) instanceof xl.x)) {
                        if (Intrinsics.areEqual(g8.l(), ul.j.f56472k) && (!g8.b() || !(((xl.n) T().get(S6)) instanceof xl.x))) {
                            xl.n nVar = (xl.n) T().get(S6);
                            String str = null;
                            AbstractC5231E abstractC5231E = nVar instanceof AbstractC5231E ? (AbstractC5231E) nVar : null;
                            if (abstractC5231E != null) {
                                C5137J c5137j = xl.o.f57813a;
                                if (!(abstractC5231E instanceof xl.x)) {
                                    str = abstractC5231E.f();
                                }
                            }
                            if (str != null) {
                                AbstractC5236d abstractC5236d = this.f58601c;
                                int c2 = s.c(g8, abstractC5236d, str);
                                boolean z5 = !abstractC5236d.f57786a.f57806e && g8.b();
                                if (c2 == -3 && ((i12 || z5) && !Z(descriptor, i11))) {
                                }
                            }
                        }
                    }
                }
                return i11;
            }
        }
        return -1;
    }

    @Override // yl.AbstractC5356b
    public xl.n o(String tag) {
        Intrinsics.d(tag, "tag");
        return (xl.n) kotlin.collections.y.o(tag, T());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AbstractC5236d json, C5227A c5227a, String str, SerialDescriptor serialDescriptor) {
        super(json, str);
        Intrinsics.d(json, "json");
        this.f58634f = c5227a;
        this.f58635g = serialDescriptor;
    }
}
