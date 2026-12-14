package F2;

import C2.AbstractC0209b;
import C2.P;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class n implements InterfaceC0375h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4853a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f4854b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0375h f4855c;

    /* renamed from: d, reason: collision with root package name */
    public u f4856d;

    /* renamed from: e, reason: collision with root package name */
    public C0369b f4857e;

    /* renamed from: f, reason: collision with root package name */
    public C0372e f4858f;

    /* renamed from: g, reason: collision with root package name */
    public InterfaceC0375h f4859g;

    /* renamed from: h, reason: collision with root package name */
    public H f4860h;

    /* renamed from: i, reason: collision with root package name */
    public C0373f f4861i;

    /* renamed from: j, reason: collision with root package name */
    public C f4862j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC0375h f4863k;

    public n(Context context, InterfaceC0375h interfaceC0375h) {
        this.f4853a = context.getApplicationContext();
        interfaceC0375h.getClass();
        this.f4855c = interfaceC0375h;
        this.f4854b = new ArrayList();
    }

    public static void e(InterfaceC0375h interfaceC0375h, F f6) {
        if (interfaceC0375h != null) {
            interfaceC0375h.o(f6);
        }
    }

    public final void a(InterfaceC0375h interfaceC0375h) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f4854b;
            if (i10 >= arrayList.size()) {
                return;
            }
            interfaceC0375h.o((F) arrayList.get(i10));
            i10++;
        }
    }

    @Override // F2.InterfaceC0375h
    public final void close() {
        InterfaceC0375h interfaceC0375h = this.f4863k;
        if (interfaceC0375h != null) {
            try {
                interfaceC0375h.close();
            } finally {
                this.f4863k = null;
            }
        }
    }

    @Override // F2.InterfaceC0375h
    public final long d(l lVar) {
        P4.y.x(this.f4863k == null);
        Uri uri = lVar.f4842a;
        String scheme = uri.getScheme();
        String str = P.f2293a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.f4853a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f4856d == null) {
                    u uVar = new u();
                    this.f4856d = uVar;
                    a(uVar);
                }
                this.f4863k = this.f4856d;
            } else {
                if (this.f4857e == null) {
                    C0369b c0369b = new C0369b(context);
                    this.f4857e = c0369b;
                    a(c0369b);
                }
                this.f4863k = this.f4857e;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f4857e == null) {
                C0369b c0369b2 = new C0369b(context);
                this.f4857e = c0369b2;
                a(c0369b2);
            }
            this.f4863k = this.f4857e;
        } else if (RemoteMessageConst.Notification.CONTENT.equals(scheme)) {
            if (this.f4858f == null) {
                C0372e c0372e = new C0372e(context);
                this.f4858f = c0372e;
                a(c0372e);
            }
            this.f4863k = this.f4858f;
        } else {
            boolean equals = "rtmp".equals(scheme);
            InterfaceC0375h interfaceC0375h = this.f4855c;
            if (equals) {
                if (this.f4859g == null) {
                    try {
                        InterfaceC0375h interfaceC0375h2 = (InterfaceC0375h) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.f4859g = interfaceC0375h2;
                        a(interfaceC0375h2);
                    } catch (ClassNotFoundException unused) {
                        AbstractC0209b.g("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e10) {
                        throw new RuntimeException("Error instantiating RTMP extension", e10);
                    }
                    if (this.f4859g == null) {
                        this.f4859g = interfaceC0375h;
                    }
                }
                this.f4863k = this.f4859g;
            } else if ("udp".equals(scheme)) {
                if (this.f4860h == null) {
                    H h6 = new H();
                    this.f4860h = h6;
                    a(h6);
                }
                this.f4863k = this.f4860h;
            } else if ("data".equals(scheme)) {
                if (this.f4861i == null) {
                    C0373f c0373f = new C0373f();
                    this.f4861i = c0373f;
                    a(c0373f);
                }
                this.f4863k = this.f4861i;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.f4862j == null) {
                    C c2 = new C(context);
                    this.f4862j = c2;
                    a(c2);
                }
                this.f4863k = this.f4862j;
            } else {
                this.f4863k = interfaceC0375h;
            }
        }
        return this.f4863k.d(lVar);
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        InterfaceC0375h interfaceC0375h = this.f4863k;
        if (interfaceC0375h == null) {
            return null;
        }
        return interfaceC0375h.getUri();
    }

    @Override // F2.InterfaceC0375h
    public final Map n() {
        InterfaceC0375h interfaceC0375h = this.f4863k;
        return interfaceC0375h == null ? Collections.EMPTY_MAP : interfaceC0375h.n();
    }

    @Override // F2.InterfaceC0375h
    public final void o(F f6) {
        f6.getClass();
        this.f4855c.o(f6);
        this.f4854b.add(f6);
        e(this.f4856d, f6);
        e(this.f4857e, f6);
        e(this.f4858f, f6);
        e(this.f4859g, f6);
        e(this.f4860h, f6);
        e(this.f4861i, f6);
        e(this.f4862j, f6);
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        InterfaceC0375h interfaceC0375h = this.f4863k;
        interfaceC0375h.getClass();
        return interfaceC0375h.read(bArr, i10, i11);
    }
}
