package E1;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f3625a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3626b;

    /* renamed from: c, reason: collision with root package name */
    public final a0 f3627c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f3628d = new Bundle();

    /* renamed from: e, reason: collision with root package name */
    public String f3629e;

    /* renamed from: f, reason: collision with root package name */
    public Uri f3630f;

    public G(CharSequence charSequence, long j10, a0 a0Var) {
        this.f3625a = charSequence;
        this.f3626b = j10;
        this.f3627c = a0Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            G g8 = (G) arrayList.get(i10);
            a0 a0Var = g8.f3627c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = g8.f3625a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", g8.f3626b);
            if (a0Var != null) {
                bundle.putCharSequence("sender", a0Var.f3669a);
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("sender_person", F.a(AbstractC0274n.h(a0Var)));
                } else {
                    bundle.putBundle("person", a0Var.b());
                }
            }
            String str = g8.f3629e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = g8.f3630f;
            if (uri != null) {
                bundle.putParcelable(Param.URI, uri);
            }
            Bundle bundle2 = g8.f3628d;
            if (bundle2 != null) {
                bundle.putBundle("extras", bundle2);
            }
            bundleArr[i10] = bundle;
        }
        return bundleArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00af, code lost:
    
        r0.add(r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList b(android.os.Parcelable[] r14) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r14.length
            r0.<init>(r1)
            r1 = 0
            r2 = r1
        L8:
            int r3 = r14.length
            if (r2 >= r3) goto Lb6
            r3 = r14[r2]
            boolean r4 = r3 instanceof android.os.Bundle
            if (r4 == 0) goto Lb2
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.lang.String r4 = "extras"
            java.lang.String r5 = "uri"
            java.lang.String r6 = "type"
            java.lang.String r7 = "sender"
            java.lang.String r8 = "sender_person"
            java.lang.String r9 = "person"
            java.lang.String r10 = "time"
            java.lang.String r11 = "text"
            r12 = 0
            boolean r13 = r3.containsKey(r11)     // Catch: java.lang.ClassCastException -> Lad
            if (r13 == 0) goto Lad
            boolean r13 = r3.containsKey(r10)     // Catch: java.lang.ClassCastException -> Lad
            if (r13 != 0) goto L32
            goto Lad
        L32:
            boolean r13 = r3.containsKey(r9)     // Catch: java.lang.ClassCastException -> Lad
            if (r13 == 0) goto L41
            android.os.Bundle r7 = r3.getBundle(r9)     // Catch: java.lang.ClassCastException -> Lad
            E1.a0 r7 = E1.a0.a(r7)     // Catch: java.lang.ClassCastException -> Lad
            goto L76
        L41:
            boolean r9 = r3.containsKey(r8)     // Catch: java.lang.ClassCastException -> Lad
            if (r9 == 0) goto L58
            int r9 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.ClassCastException -> Lad
            r13 = 28
            if (r9 < r13) goto L58
            android.os.Parcelable r7 = r3.getParcelable(r8)     // Catch: java.lang.ClassCastException -> Lad
            android.app.Person r7 = (android.app.Person) r7     // Catch: java.lang.ClassCastException -> Lad
            E1.a0 r7 = E1.AbstractC0274n.b(r7)     // Catch: java.lang.ClassCastException -> Lad
            goto L76
        L58:
            boolean r8 = r3.containsKey(r7)     // Catch: java.lang.ClassCastException -> Lad
            if (r8 == 0) goto L75
            java.lang.CharSequence r7 = r3.getCharSequence(r7)     // Catch: java.lang.ClassCastException -> Lad
            E1.a0 r8 = new E1.a0     // Catch: java.lang.ClassCastException -> Lad
            r8.<init>()     // Catch: java.lang.ClassCastException -> Lad
            r8.f3669a = r7     // Catch: java.lang.ClassCastException -> Lad
            r8.f3670b = r12     // Catch: java.lang.ClassCastException -> Lad
            r8.f3671c = r12     // Catch: java.lang.ClassCastException -> Lad
            r8.f3672d = r12     // Catch: java.lang.ClassCastException -> Lad
            r8.f3673e = r1     // Catch: java.lang.ClassCastException -> Lad
            r8.f3674f = r1     // Catch: java.lang.ClassCastException -> Lad
            r7 = r8
            goto L76
        L75:
            r7 = r12
        L76:
            E1.G r8 = new E1.G     // Catch: java.lang.ClassCastException -> Lad
            java.lang.CharSequence r9 = r3.getCharSequence(r11)     // Catch: java.lang.ClassCastException -> Lad
            long r10 = r3.getLong(r10)     // Catch: java.lang.ClassCastException -> Lad
            r8.<init>(r9, r10, r7)     // Catch: java.lang.ClassCastException -> Lad
            boolean r7 = r3.containsKey(r6)     // Catch: java.lang.ClassCastException -> Lad
            if (r7 == 0) goto L9d
            boolean r7 = r3.containsKey(r5)     // Catch: java.lang.ClassCastException -> Lad
            if (r7 == 0) goto L9d
            java.lang.String r6 = r3.getString(r6)     // Catch: java.lang.ClassCastException -> Lad
            android.os.Parcelable r5 = r3.getParcelable(r5)     // Catch: java.lang.ClassCastException -> Lad
            android.net.Uri r5 = (android.net.Uri) r5     // Catch: java.lang.ClassCastException -> Lad
            r8.f3629e = r6     // Catch: java.lang.ClassCastException -> Lad
            r8.f3630f = r5     // Catch: java.lang.ClassCastException -> Lad
        L9d:
            boolean r5 = r3.containsKey(r4)     // Catch: java.lang.ClassCastException -> Lad
            if (r5 == 0) goto Lac
            android.os.Bundle r5 = r8.f3628d     // Catch: java.lang.ClassCastException -> Lad
            android.os.Bundle r3 = r3.getBundle(r4)     // Catch: java.lang.ClassCastException -> Lad
            r5.putAll(r3)     // Catch: java.lang.ClassCastException -> Lad
        Lac:
            r12 = r8
        Lad:
            if (r12 == 0) goto Lb2
            r0.add(r12)
        Lb2:
            int r2 = r2 + 1
            goto L8
        Lb6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.G.b(android.os.Parcelable[]):java.util.ArrayList");
    }

    public final Notification.MessagingStyle.Message c() {
        Notification.MessagingStyle.Message a2;
        int i10 = Build.VERSION.SDK_INT;
        long j10 = this.f3626b;
        CharSequence charSequence = this.f3625a;
        a0 a0Var = this.f3627c;
        if (i10 >= 28) {
            a2 = F.b(charSequence, j10, a0Var != null ? AbstractC0274n.h(a0Var) : null);
        } else {
            a2 = E.a(charSequence, j10, a0Var != null ? a0Var.f3669a : null);
        }
        String str = this.f3629e;
        if (str != null) {
            E.b(a2, str, this.f3630f);
        }
        return a2;
    }
}
