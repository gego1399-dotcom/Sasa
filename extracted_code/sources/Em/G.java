package Em;

import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes4.dex */
public final class G extends e0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4338c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f4339d;

    /* renamed from: e, reason: collision with root package name */
    public final int f4340e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f4341f;

    public /* synthetic */ G(int i10, int i11, Method method, boolean z5) {
        this.f4338c = i11;
        this.f4339d = method;
        this.f4340e = i10;
        this.f4341f = z5;
    }

    @Override // Em.e0
    public final void a(S s6, Object obj) {
        switch (this.f4338c) {
            case 0:
                Map map = (Map) obj;
                int i10 = this.f4340e;
                Method method = this.f4339d;
                if (map == null) {
                    throw e0.m(method, i10, "Field map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw e0.m(method, i10, "Field map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw e0.m(method, i10, A.B.m("Field map contained null value for key '", str, "'."), new Object[0]);
                    }
                    String obj2 = value.toString();
                    if (obj2 == null) {
                        throw e0.m(method, i10, "Field map value '" + value + "' converted to null by " + C0298c.class.getName() + " for key '" + str + "'.", new Object[0]);
                    }
                    io.sentry.internal.debugmeta.b bVar = s6.f4374j;
                    if (this.f4341f) {
                        bVar.B(str, obj2);
                    } else {
                        bVar.A(str, obj2);
                    }
                }
                return;
            case 1:
                Map map2 = (Map) obj;
                int i11 = this.f4340e;
                Method method2 = this.f4339d;
                if (map2 == null) {
                    throw e0.m(method2, i11, "Header map was null.", new Object[0]);
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    if (str2 == null) {
                        throw e0.m(method2, i11, "Header map contained null key.", new Object[0]);
                    }
                    Object value2 = entry2.getValue();
                    if (value2 == null) {
                        throw e0.m(method2, i11, A.B.m("Header map contained null value for key '", str2, "'."), new Object[0]);
                    }
                    s6.a(str2, value2.toString(), this.f4341f);
                }
                return;
            default:
                Map map3 = (Map) obj;
                int i12 = this.f4340e;
                Method method3 = this.f4339d;
                if (map3 == null) {
                    throw e0.m(method3, i12, "Query map was null", new Object[0]);
                }
                for (Map.Entry entry3 : map3.entrySet()) {
                    String str3 = (String) entry3.getKey();
                    if (str3 == null) {
                        throw e0.m(method3, i12, "Query map contained null key.", new Object[0]);
                    }
                    Object value3 = entry3.getValue();
                    if (value3 == null) {
                        throw e0.m(method3, i12, A.B.m("Query map contained null value for key '", str3, "'."), new Object[0]);
                    }
                    String obj3 = value3.toString();
                    if (obj3 == null) {
                        throw e0.m(method3, i12, "Query map value '" + value3 + "' converted to null by " + C0298c.class.getName() + " for key '" + str3 + "'.", new Object[0]);
                    }
                    s6.b(str3, obj3, this.f4341f);
                }
                return;
        }
    }
}
