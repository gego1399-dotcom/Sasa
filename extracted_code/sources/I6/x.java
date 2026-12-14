package I6;

import E6.E;
import L6.C0577c;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.talabat.R;
import java.io.InputStream;

/* loaded from: classes3.dex */
public final class x implements r, Q6.a, U3.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7573a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources f7574b;

    public /* synthetic */ x(Resources resources, int i10) {
        this.f7573a = i10;
        this.f7574b = resources;
    }

    @Override // I6.r
    public q R0(w wVar) {
        switch (this.f7573a) {
            case 0:
                return new C0509b(this.f7574b, wVar.a(Uri.class, AssetFileDescriptor.class));
            case 1:
                return new C0509b(this.f7574b, wVar.a(Uri.class, InputStream.class));
            default:
                return new C0509b(this.f7574b, A.f7509b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(androidx.media3.common.b r8) {
        /*
            r7 = this;
            java.lang.String r0 = r8.f21800d
            java.lang.String r1 = r8.f21798b
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r3 = ""
            if (r2 != 0) goto L2b
            java.lang.String r2 = "und"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L15
            goto L2b
        L15:
            java.util.Locale r0 = java.util.Locale.forLanguageTag(r0)
            java.lang.String r2 = C2.P.f2293a
            java.util.Locale$Category r2 = java.util.Locale.Category.DISPLAY
            java.util.Locale r2 = java.util.Locale.getDefault(r2)
            java.lang.String r0 = r0.getDisplayName(r2)
            boolean r4 = android.text.TextUtils.isEmpty(r0)
            if (r4 == 0) goto L2d
        L2b:
            r0 = r3
            goto L4e
        L2d:
            r4 = 1
            r5 = 0
            int r4 = r0.offsetByCodePoints(r5, r4)     // Catch: java.lang.IndexOutOfBoundsException -> L4e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.IndexOutOfBoundsException -> L4e
            r6.<init>()     // Catch: java.lang.IndexOutOfBoundsException -> L4e
            java.lang.String r5 = r0.substring(r5, r4)     // Catch: java.lang.IndexOutOfBoundsException -> L4e
            java.lang.String r2 = r5.toUpperCase(r2)     // Catch: java.lang.IndexOutOfBoundsException -> L4e
            r6.append(r2)     // Catch: java.lang.IndexOutOfBoundsException -> L4e
            java.lang.String r2 = r0.substring(r4)     // Catch: java.lang.IndexOutOfBoundsException -> L4e
            r6.append(r2)     // Catch: java.lang.IndexOutOfBoundsException -> L4e
            java.lang.String r0 = r6.toString()     // Catch: java.lang.IndexOutOfBoundsException -> L4e
        L4e:
            java.lang.String r8 = r7.b(r8)
            java.lang.String[] r8 = new java.lang.String[]{r0, r8}
            java.lang.String r8 = r7.c(r8)
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 == 0) goto L68
            boolean r8 = android.text.TextUtils.isEmpty(r1)
            if (r8 == 0) goto L67
            r1 = r3
        L67:
            r8 = r1
        L68:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: I6.x.a(androidx.media3.common.b):java.lang.String");
    }

    public String b(androidx.media3.common.b bVar) {
        int i10 = bVar.f21802f;
        int i11 = i10 & 2;
        Resources resources = this.f7574b;
        String string = i11 != 0 ? resources.getString(R.string.exo_track_role_alternate) : "";
        if ((i10 & 4) != 0) {
            string = c(string, resources.getString(R.string.exo_track_role_supplementary));
        }
        if ((i10 & 8) != 0) {
            string = c(string, resources.getString(R.string.exo_track_role_commentary));
        }
        return (i10 & 1088) != 0 ? c(string, resources.getString(R.string.exo_track_role_closed_captions)) : string;
    }

    public String c(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (!str2.isEmpty()) {
                str = TextUtils.isEmpty(str) ? str2 : this.f7574b.getString(R.string.exo_item_list, str, str2);
            }
        }
        return str;
    }

    @Override // Q6.a
    public E o(E e10, C6.i iVar) {
        if (e10 == null) {
            return null;
        }
        return new C0577c(this.f7574b, e10);
    }

    public x(Resources resources) {
        this.f7573a = 4;
        resources.getClass();
        this.f7574b = resources;
    }
}
