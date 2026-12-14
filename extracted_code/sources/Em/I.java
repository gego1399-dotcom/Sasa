package Em;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes4.dex */
public final class I extends e0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4345c = 1;

    /* renamed from: d, reason: collision with root package name */
    public final Method f4346d;

    /* renamed from: e, reason: collision with root package name */
    public final int f4347e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC0310o f4348f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f4349g;

    public I(Method method, int i10, InterfaceC0310o interfaceC0310o, String str) {
        this.f4346d = method;
        this.f4347e = i10;
        this.f4348f = interfaceC0310o;
        this.f4349g = str;
    }

    @Override // Em.e0
    public final void a(S s6, Object obj) {
        switch (this.f4345c) {
            case 0:
                if (obj == null) {
                    return;
                }
                try {
                    Gl.G g8 = (Gl.G) this.f4348f.h(obj);
                    s6.f4373i.s((Gl.r) this.f4349g, g8);
                    return;
                } catch (IOException e10) {
                    throw e0.m(this.f4346d, this.f4347e, Rh.C.q("Unable to convert ", " to RequestBody", obj), e10);
                }
            default:
                Map map = (Map) obj;
                int i10 = this.f4347e;
                Method method = this.f4346d;
                if (map == null) {
                    throw e0.m(method, i10, "Part map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw e0.m(method, i10, "Part map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw e0.m(method, i10, A.B.m("Part map contained null value for key '", str, "'."), new Object[0]);
                    }
                    s6.f4373i.s(Vb.c.M("Content-Disposition", A.B.m("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", (String) this.f4349g), (Gl.G) this.f4348f.h(value));
                }
                return;
        }
    }

    public I(Method method, int i10, Gl.r rVar, InterfaceC0310o interfaceC0310o) {
        this.f4346d = method;
        this.f4347e = i10;
        this.f4349g = rVar;
        this.f4348f = interfaceC0310o;
    }
}
