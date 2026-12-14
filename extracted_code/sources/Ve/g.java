package ve;

import com.adjust.sdk.Constants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h1.AbstractC3533l;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class g implements se.e {

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f56826f = Charset.forName(Constants.ENCODING);

    /* renamed from: g, reason: collision with root package name */
    public static final se.c f56827g = new se.c("key", AbstractC3533l.n(AbstractC3533l.m(e.class, new C5056a(1))));

    /* renamed from: h, reason: collision with root package name */
    public static final se.c f56828h = new se.c(AppMeasurementSdk.ConditionalUserProperty.VALUE, AbstractC3533l.n(AbstractC3533l.m(e.class, new C5056a(2))));

    /* renamed from: i, reason: collision with root package name */
    public static final f f56829i = new f(0);

    /* renamed from: a, reason: collision with root package name */
    public OutputStream f56830a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f56831b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f56832c;

    /* renamed from: d, reason: collision with root package name */
    public final se.d f56833d;

    /* renamed from: e, reason: collision with root package name */
    public final i f56834e = new i(this);

    public g(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2, se.d dVar) {
        this.f56830a = byteArrayOutputStream;
        this.f56831b = hashMap;
        this.f56832c = hashMap2;
        this.f56833d = dVar;
    }

    public static int j(se.c cVar) {
        e eVar = (e) ((Annotation) cVar.f54874b.get(e.class));
        if (eVar != null) {
            return ((C5056a) eVar).f56821b;
        }
        throw new se.b("Field has no @Protobuf config");
    }

    public final void a(se.c cVar, double d7, boolean z5) {
        if (z5 && d7 == 0.0d) {
            return;
        }
        k((j(cVar) << 3) | 1);
        this.f56830a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d7).array());
    }

    @Override // se.e
    public final se.e b(se.c cVar, double d7) {
        a(cVar, d7, true);
        return this;
    }

    @Override // se.e
    public final se.e c(se.c cVar, int i10) {
        g(cVar, i10, true);
        return this;
    }

    @Override // se.e
    public final se.e d(se.c cVar, long j10) {
        if (j10 == 0) {
            return this;
        }
        e eVar = (e) ((Annotation) cVar.f54874b.get(e.class));
        if (eVar == null) {
            throw new se.b("Field has no @Protobuf config");
        }
        k(((C5056a) eVar).f56821b << 3);
        l(j10);
        return this;
    }

    @Override // se.e
    public final se.e e(se.c cVar, boolean z5) {
        g(cVar, z5 ? 1 : 0, true);
        return this;
    }

    @Override // se.e
    public final se.e f(se.c cVar, Object obj) {
        h(cVar, obj, true);
        return this;
    }

    public final void g(se.c cVar, int i10, boolean z5) {
        if (z5 && i10 == 0) {
            return;
        }
        e eVar = (e) ((Annotation) cVar.f54874b.get(e.class));
        if (eVar == null) {
            throw new se.b("Field has no @Protobuf config");
        }
        k(((C5056a) eVar).f56821b << 3);
        k(i10);
    }

    public final void h(se.c cVar, Object obj, boolean z5) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z5 && charSequence.length() == 0) {
                return;
            }
            k((j(cVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f56826f);
            k(bytes.length);
            this.f56830a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                h(cVar, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                i(f56829i, cVar, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            a(cVar, ((Double) obj).doubleValue(), z5);
            return;
        }
        if (obj instanceof Float) {
            float floatValue = ((Float) obj).floatValue();
            if (z5 && floatValue == BitmapDescriptorFactory.HUE_RED) {
                return;
            }
            k((j(cVar) << 3) | 5);
            this.f56830a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
            return;
        }
        if (obj instanceof Number) {
            long longValue = ((Number) obj).longValue();
            if (z5 && longValue == 0) {
                return;
            }
            e eVar = (e) ((Annotation) cVar.f54874b.get(e.class));
            if (eVar == null) {
                throw new se.b("Field has no @Protobuf config");
            }
            k(((C5056a) eVar).f56821b << 3);
            l(longValue);
            return;
        }
        if (obj instanceof Boolean) {
            g(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z5);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z5 && bArr.length == 0) {
                return;
            }
            k((j(cVar) << 3) | 2);
            k(bArr.length);
            this.f56830a.write(bArr);
            return;
        }
        se.d dVar = (se.d) this.f56831b.get(obj.getClass());
        if (dVar != null) {
            i(dVar, cVar, obj, z5);
            return;
        }
        se.f fVar = (se.f) this.f56832c.get(obj.getClass());
        if (fVar != null) {
            i iVar = this.f56834e;
            iVar.f56836a = false;
            iVar.f56838c = cVar;
            iVar.f56837b = z5;
            fVar.a(obj, iVar);
            return;
        }
        if (obj instanceof InterfaceC5058c) {
            g(cVar, ((InterfaceC5058c) obj).getNumber(), true);
        } else if (obj instanceof Enum) {
            g(cVar, ((Enum) obj).ordinal(), true);
        } else {
            i(this.f56833d, cVar, obj, z5);
        }
    }

    public final void i(se.d dVar, se.c cVar, Object obj, boolean z5) {
        C5057b c5057b = new C5057b();
        c5057b.f56822a = 0L;
        try {
            OutputStream outputStream = this.f56830a;
            this.f56830a = c5057b;
            try {
                dVar.a(obj, this);
                this.f56830a = outputStream;
                long j10 = c5057b.f56822a;
                c5057b.close();
                if (z5 && j10 == 0) {
                    return;
                }
                k((j(cVar) << 3) | 2);
                l(j10);
                dVar.a(obj, this);
            } catch (Throwable th2) {
                this.f56830a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                c5057b.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public final void k(int i10) {
        while ((i10 & (-128)) != 0) {
            this.f56830a.write((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.f56830a.write(i10 & 127);
    }

    public final void l(long j10) {
        while (((-128) & j10) != 0) {
            this.f56830a.write((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.f56830a.write(((int) j10) & 127);
    }
}
