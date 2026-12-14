package Ig;

import com.huawei.hms.framework.common.ContainerUtils;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* renamed from: Ig.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0521g extends r {

    /* renamed from: q, reason: collision with root package name */
    public static final C0520f f8038q = new C0520f(0);

    /* renamed from: r, reason: collision with root package name */
    public static final C0520f f8039r = new C0520f(3);
    public final /* synthetic */ int n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final r f8040o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f8041p;

    public C0521g(r rVar, String str) {
        this.f8040o = rVar;
        this.f8041p = str;
    }

    @Override // Ig.r
    public final Object fromJson(y yVar) {
        switch (this.n) {
            case 0:
                ArrayList arrayList = new ArrayList();
                yVar.N0();
                while (yVar.hasNext()) {
                    arrayList.add(this.f8040o.fromJson(yVar));
                }
                yVar.I0();
                Object newInstance = Array.newInstance((Class<?>) this.f8041p, arrayList.size());
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    Array.set(newInstance, i10, arrayList.get(i10));
                }
                return newInstance;
            case 1:
                I i11 = new I();
                yVar.D();
                while (yVar.hasNext()) {
                    yVar.f();
                    Object fromJson = this.f8040o.fromJson(yVar);
                    Object fromJson2 = ((r) this.f8041p).fromJson(yVar);
                    Object put = i11.put(fromJson, fromJson2);
                    if (put != null) {
                        throw new C0533t("Map key '" + fromJson + "' has multiple values at path " + yVar.a() + ": " + put + " and " + fromJson2);
                    }
                }
                yVar.F();
                return i11;
            default:
                return this.f8040o.fromJson(yVar);
        }
    }

    @Override // Ig.r
    public boolean isLenient() {
        switch (this.n) {
            case 2:
                return this.f8040o.isLenient();
            default:
                return super.isLenient();
        }
    }

    @Override // Ig.r
    public final void toJson(E e10, Object obj) {
        switch (this.n) {
            case 0:
                e10.a();
                int length = Array.getLength(obj);
                for (int i10 = 0; i10 < length; i10++) {
                    this.f8040o.toJson(e10, Array.get(obj, i10));
                }
                e10.d();
                return;
            case 1:
                e10.b();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    if (entry.getKey() == null) {
                        throw new C0533t("Map key is null at " + e10.f());
                    }
                    int i11 = e10.i();
                    if (i11 != 5 && i11 != 3) {
                        throw new IllegalStateException("Nesting problem.");
                    }
                    e10.f7958h = true;
                    this.f8040o.toJson(e10, entry.getKey());
                    ((r) this.f8041p).toJson(e10, entry.getValue());
                }
                e10.e();
                return;
            default:
                String str = e10.f7955e;
                if (str == null) {
                    str = "";
                }
                e10.k((String) this.f8041p);
                try {
                    this.f8040o.toJson(e10, obj);
                    return;
                } finally {
                    e10.k(str);
                }
        }
    }

    public final String toString() {
        switch (this.n) {
            case 0:
                return this.f8040o + ".array()";
            case 1:
                return "JsonAdapter(" + this.f8040o + ContainerUtils.KEY_VALUE_DELIMITER + ((r) this.f8041p) + ")";
            default:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f8040o);
                sb2.append(".indent(\"");
                return A.B.q(sb2, (String) this.f8041p, "\")");
        }
    }

    public C0521g(M m, Type type, Type type2) {
        Set set = Kg.f.f9236a;
        this.f8040o = m.b(type, set, null);
        this.f8041p = m.b(type2, set, null);
    }

    public C0521g(Class cls, r rVar) {
        this.f8041p = cls;
        this.f8040o = rVar;
    }
}
