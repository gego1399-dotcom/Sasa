package R1;

import android.os.Build;
import android.view.View;
import com.talabat.R;

/* loaded from: classes3.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final int f13100a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f13101b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13102c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f13104e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public J(int i10) {
        this(R.id.tag_screen_reader_focusable, Boolean.class, 0, 28);
        this.f13104e = i10;
        switch (i10) {
            case 1:
                this(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28);
                break;
            case 2:
                this(R.id.tag_state_description, CharSequence.class, 64, 30);
                break;
            case 3:
                this(R.id.tag_accessibility_heading, Boolean.class, 0, 28);
                break;
            default:
                break;
        }
    }

    public final Object a(View view) {
        if (Build.VERSION.SDK_INT < this.f13102c) {
            Object tag = view.getTag(this.f13100a);
            if (this.f13101b.isInstance(tag)) {
                return tag;
            }
            return null;
        }
        switch (this.f13104e) {
            case 0:
                return Boolean.valueOf(Q.c(view));
            case 1:
                return Q.a(view);
            case 2:
                return T.b(view);
            default:
                return Boolean.valueOf(Q.b(view));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        if (r0 == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0054, code lost:
    
        r0 = !r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008a, code lost:
    
        if (r0 == r1) goto L25;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0031. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(android.view.View r5, java.lang.Object r6) {
        /*
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            int r1 = r4.f13102c
            if (r0 < r1) goto L2b
            int r0 = r4.f13104e
            switch(r0) {
                case 0: goto L21;
                case 1: goto L1b;
                case 2: goto L15;
                default: goto Lb;
            }
        Lb:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            R1.Q.d(r5, r6)
            goto L2a
        L15:
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            R1.T.c(r5, r6)
            goto L2a
        L1b:
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            R1.Q.e(r5, r6)
            goto L2a
        L21:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            R1.Q.f(r5, r6)
        L2a:
            return
        L2b:
            java.lang.Object r0 = r4.a(r5)
            int r1 = r4.f13104e
            switch(r1) {
                case 0: goto L6d;
                case 1: goto L63;
                case 2: goto L57;
                default: goto L34;
            }
        L34:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r1 = r6
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L45
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L45
            r0 = r3
            goto L46
        L45:
            r0 = r2
        L46:
            if (r1 == 0) goto L50
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L50
            r1 = r3
            goto L51
        L50:
            r1 = r2
        L51:
            if (r0 != r1) goto L54
        L53:
            r2 = r3
        L54:
            r0 = r2 ^ 1
            goto L8d
        L57:
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1 = r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r0 = android.text.TextUtils.equals(r0, r1)
        L60:
            r0 = r0 ^ 1
            goto L8d
        L63:
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1 = r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            goto L60
        L6d:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r1 = r6
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L7e
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7e
            r0 = r3
            goto L7f
        L7e:
            r0 = r2
        L7f:
            if (r1 == 0) goto L89
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L89
            r1 = r3
            goto L8a
        L89:
            r1 = r2
        L8a:
            if (r0 != r1) goto L54
            goto L53
        L8d:
            if (r0 == 0) goto Lba
            android.view.View$AccessibilityDelegate r0 = R1.W.c(r5)
            if (r0 != 0) goto L97
            r0 = 0
            goto La6
        L97:
            boolean r1 = r0 instanceof R1.C0745a
            if (r1 == 0) goto La0
            R1.a r0 = (R1.C0745a) r0
            R1.b r0 = r0.f13126a
            goto La6
        La0:
            R1.b r1 = new R1.b
            r1.<init>(r0)
            r0 = r1
        La6:
            if (r0 != 0) goto Lad
            R1.b r0 = new R1.b
            r0.<init>()
        Lad:
            R1.W.l(r5, r0)
            int r0 = r4.f13100a
            r5.setTag(r0, r6)
            int r6 = r4.f13103d
            R1.W.g(r5, r6)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: R1.J.b(android.view.View, java.lang.Object):void");
    }

    public J(int i10, Class cls, int i11, int i12) {
        this.f13100a = i10;
        this.f13101b = cls;
        this.f13103d = i11;
        this.f13102c = i12;
    }
}
