package Gl;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.adjust.sdk.Constants;
import com.facebook.GraphRequest$ParcelableResourceWithMimeType;
import com.huawei.hms.framework.common.ContainerUtils;
import j$.net.URLEncoder;
import java.io.FilterOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import nc.C4415t;

/* renamed from: Gl.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0413j implements ya.u {

    /* renamed from: a, reason: collision with root package name */
    public boolean f5934a = true;

    /* renamed from: b, reason: collision with root package name */
    public boolean f5935b;

    /* renamed from: c, reason: collision with root package name */
    public Object f5936c;

    /* renamed from: d, reason: collision with root package name */
    public Object f5937d;

    public C0414k a() {
        return new C0414k(this.f5934a, this.f5935b, (String[]) this.f5936c, (String[]) this.f5937d);
    }

    public void b(C0412i... cipherSuites) {
        Intrinsics.d(cipherSuites, "cipherSuites");
        if (!this.f5934a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(cipherSuites.length);
        for (C0412i c0412i : cipherSuites) {
            arrayList.add(c0412i.f5933a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void c(String... cipherSuites) {
        Intrinsics.d(cipherSuites, "cipherSuites");
        if (!this.f5934a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        if (cipherSuites.length == 0) {
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        this.f5936c = (String[]) cipherSuites.clone();
    }

    public void d(N... nArr) {
        if (!this.f5934a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(nArr.length);
        for (N n : nArr) {
            arrayList.add(n.f5882a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        f((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // ya.u
    public void e(String key, String value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        h(key, null, null);
        k("%s", value);
        m();
        Na.D d7 = (Na.D) this.f5937d;
        if (d7 == null) {
            return;
        }
        d7.a(value, Intrinsics.j(key, "    "));
    }

    public void f(String... tlsVersions) {
        Intrinsics.d(tlsVersions, "tlsVersions");
        if (!this.f5934a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        if (tlsVersions.length == 0) {
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        this.f5937d = (String[]) tlsVersions.clone();
    }

    public void g(String str, Object... args) {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f5936c;
        Intrinsics.d(args, "args");
        if (this.f5935b) {
            Locale locale = Locale.US;
            Object[] copyOf = Arrays.copyOf(args, args.length);
            String encode = URLEncoder.encode(String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length)), Constants.ENCODING);
            Intrinsics.c(encode, "encode(String.format(Locale.US, format, *args), \"UTF-8\")");
            byte[] bytes = encode.getBytes(kotlin.text.a.f50919a);
            Intrinsics.c(bytes, "(this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes);
            return;
        }
        if (this.f5934a) {
            Charset charset = kotlin.text.a.f50919a;
            byte[] bytes2 = "--".getBytes(charset);
            Intrinsics.c(bytes2, "(this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes2);
            String str2 = ya.v.f58450j;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes3 = str2.getBytes(charset);
            Intrinsics.c(bytes3, "(this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes3);
            byte[] bytes4 = "\r\n".getBytes(charset);
            Intrinsics.c(bytes4, "(this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes4);
            this.f5934a = false;
        }
        Object[] copyOf2 = Arrays.copyOf(args, args.length);
        byte[] bytes5 = String.format(str, Arrays.copyOf(copyOf2, copyOf2.length)).getBytes(kotlin.text.a.f50919a);
        Intrinsics.c(bytes5, "(this as java.lang.String).getBytes(charset)");
        filterOutputStream.write(bytes5);
    }

    public void h(String str, String str2, String str3) {
        if (this.f5935b) {
            FilterOutputStream filterOutputStream = (FilterOutputStream) this.f5936c;
            byte[] bytes = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1)).getBytes(kotlin.text.a.f50919a);
            Intrinsics.c(bytes, "(this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes);
            return;
        }
        g("Content-Disposition: form-data; name=\"%s\"", str);
        if (str2 != null) {
            g("; filename=\"%s\"", str2);
        }
        k("", new Object[0]);
        if (str3 != null) {
            k("%s: %s", "Content-Type", str3);
        }
        k("", new Object[0]);
    }

    public void i(String key, Uri contentUri, String str) {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f5936c;
        Intrinsics.d(key, "key");
        Intrinsics.d(contentUri, "contentUri");
        if (str == null) {
            str = "content/unknown";
        }
        h(key, key, str);
        int I10 = P4.y.I(ya.o.a().getContentResolver().openInputStream(contentUri), filterOutputStream);
        k("", new Object[0]);
        m();
        ((Na.D) this.f5937d).a(String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(I10)}, 1)), Intrinsics.j(key, "    "));
    }

    public void j(String key, ParcelFileDescriptor descriptor, String str) {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f5936c;
        Intrinsics.d(key, "key");
        Intrinsics.d(descriptor, "descriptor");
        if (str == null) {
            str = "content/unknown";
        }
        h(key, key, str);
        int I10 = P4.y.I(new ParcelFileDescriptor.AutoCloseInputStream(descriptor), filterOutputStream);
        k("", new Object[0]);
        m();
        ((Na.D) this.f5937d).a(String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(I10)}, 1)), Intrinsics.j(key, "    "));
    }

    public void k(String str, Object... objArr) {
        g(str, Arrays.copyOf(objArr, objArr.length));
        if (this.f5935b) {
            return;
        }
        g("\r\n", new Object[0]);
    }

    public void l(String key, Object obj, ya.v vVar) {
        Na.D d7 = (Na.D) this.f5937d;
        Intrinsics.d(key, "key");
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f5936c;
        String str = ya.v.f58450j;
        if (C4415t.j(obj)) {
            e(key, C4415t.d(obj));
            return;
        }
        if (obj instanceof Bitmap) {
            h(key, key, "image/png");
            ((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 100, filterOutputStream);
            k("", new Object[0]);
            m();
            d7.a("<Image>", Intrinsics.j(key, "    "));
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            h(key, key, "content/unknown");
            filterOutputStream.write(bArr);
            k("", new Object[0]);
            m();
            d7.a(String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bArr.length)}, 1)), Intrinsics.j(key, "    "));
            return;
        }
        if (obj instanceof Uri) {
            i(key, (Uri) obj, null);
            return;
        }
        if (obj instanceof ParcelFileDescriptor) {
            j(key, (ParcelFileDescriptor) obj, null);
            return;
        }
        if (!(obj instanceof GraphRequest$ParcelableResourceWithMimeType)) {
            throw new IllegalArgumentException("value is not a supported type.");
        }
        GraphRequest$ParcelableResourceWithMimeType graphRequest$ParcelableResourceWithMimeType = (GraphRequest$ParcelableResourceWithMimeType) obj;
        Parcelable parcelable = graphRequest$ParcelableResourceWithMimeType.f26772b;
        String str2 = graphRequest$ParcelableResourceWithMimeType.f26771a;
        if (parcelable instanceof ParcelFileDescriptor) {
            j(key, (ParcelFileDescriptor) parcelable, str2);
        } else {
            if (!(parcelable instanceof Uri)) {
                throw new IllegalArgumentException("value is not a supported type.");
            }
            i(key, (Uri) parcelable, str2);
        }
    }

    public void m() {
        if (!this.f5935b) {
            k("--%s", ya.v.f58450j);
            return;
        }
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f5936c;
        byte[] bytes = ContainerUtils.FIELD_DELIMITER.getBytes(kotlin.text.a.f50919a);
        Intrinsics.c(bytes, "(this as java.lang.String).getBytes(charset)");
        filterOutputStream.write(bytes);
    }
}
