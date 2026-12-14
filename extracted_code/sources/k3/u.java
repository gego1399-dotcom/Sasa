package k3;

import C2.P;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f50503c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a, reason: collision with root package name */
    public int f50504a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f50505b = -1;

    public final boolean a(String str) {
        Matcher matcher = f50503c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String group = matcher.group(1);
            String str2 = P.f2293a;
            int parseInt = Integer.parseInt(group, 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f50504a = parseInt;
            this.f50505b = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007b, code lost:
    
        if (r0.apply(r6) != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(z2.D r10) {
        /*
            r9 = this;
            F2.p r0 = new F2.p
            r1 = 2
            r0.<init>(r1)
            r10.getClass()
            hd.E r1 = hd.J.z()
            z2.C[] r10 = r10.f58760a
            int r2 = r10.length
            r3 = 0
            r4 = r3
        L12:
            r5 = 0
            if (r4 >= r2) goto L38
            r6 = r10[r4]
            java.lang.Class r7 = r6.getClass()
            java.lang.Class<y3.e> r8 = y3.C5295e.class
            boolean r7 = r8.isAssignableFrom(r7)
            if (r7 == 0) goto L30
            java.lang.Object r6 = r8.cast(r6)
            z2.C r6 = (z2.InterfaceC5374C) r6
            boolean r7 = r0.apply(r6)
            if (r7 == 0) goto L30
            r5 = r6
        L30:
            if (r5 == 0) goto L35
            r1.b(r5)
        L35:
            int r4 = r4 + 1
            goto L12
        L38:
            hd.l0 r0 = r1.g()
            hd.F r0 = r0.listIterator(r3)
        L40:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L55
            java.lang.Object r1 = r0.next()
            y3.e r1 = (y3.C5295e) r1
            java.lang.String r1 = r1.f58214d
            boolean r1 = r9.a(r1)
            if (r1 == 0) goto L40
            goto La3
        L55:
            F2.p r0 = new F2.p
            r1 = 3
            r0.<init>(r1)
            hd.E r1 = hd.J.z()
            int r2 = r10.length
            r4 = r3
        L61:
            if (r4 >= r2) goto L87
            r6 = r10[r4]
            java.lang.Class r7 = r6.getClass()
            java.lang.Class<y3.l> r8 = y3.C5302l.class
            boolean r7 = r8.isAssignableFrom(r7)
            if (r7 == 0) goto L7e
            java.lang.Object r6 = r8.cast(r6)
            z2.C r6 = (z2.InterfaceC5374C) r6
            boolean r7 = r0.apply(r6)
            if (r7 == 0) goto L7e
            goto L7f
        L7e:
            r6 = r5
        L7f:
            if (r6 == 0) goto L84
            r1.b(r6)
        L84:
            int r4 = r4 + 1
            goto L61
        L87:
            hd.l0 r10 = r1.g()
            hd.F r10 = r10.listIterator(r3)
        L8f:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto La3
            java.lang.Object r0 = r10.next()
            y3.l r0 = (y3.C5302l) r0
            java.lang.String r0 = r0.f58228d
            boolean r0 = r9.a(r0)
            if (r0 == 0) goto L8f
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k3.u.b(z2.D):void");
    }
}
