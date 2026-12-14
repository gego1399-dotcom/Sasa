package io.sentry.android.replay.viewhierarchy;

import a1.AbstractC1110j;
import a1.C1111k;
import a1.t;
import a1.v;
import io.sentry.android.replay.x;
import io.sentry.m1;
import java.lang.ref.WeakReference;
import kotlin.LazyKt;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import y.C5252J;

/* loaded from: classes4.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f48965a = LazyKt.a(j.f50884b, a.f48964c);

    /* renamed from: b, reason: collision with root package name */
    public static boolean f48966b;

    /* renamed from: c, reason: collision with root package name */
    public static WeakReference f48967c;

    public static boolean a(C1111k c1111k, boolean z5, m1 m1Var) {
        String str;
        String str2 = c1111k != null ? (String) t.d(c1111k, x.f48981a) : null;
        if (Intrinsics.areEqual(str2, "unmask")) {
            m1Var.trackCustomMasking();
            return false;
        }
        if (Intrinsics.areEqual(str2, "mask")) {
            m1Var.trackCustomMasking();
            return true;
        }
        if (z5) {
            str = m1.IMAGE_VIEW_CLASS_NAME;
        } else {
            if (c1111k != null) {
                C5252J c5252j = c1111k.f19655a;
                if (c5252j.c(v.f19697A) || c5252j.c(AbstractC1110j.f19641j) || c5252j.c(v.f19701E)) {
                    str = m1.TEXT_VIEW_CLASS_NAME;
                }
            }
            str = "android.view.View";
        }
        if (m1Var.getUnmaskViewClasses().contains(str)) {
            return false;
        }
        return m1Var.getMaskViewClasses().contains(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:182:0x01eb, code lost:
    
        r7 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01b9, code lost:
    
        if (r0.f19655a.c(a1.v.f19724o) == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01db, code lost:
    
        if (r0.f19655a.c(a1.AbstractC1110j.f19641j) == true) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01e9, code lost:
    
        if (r0.f19655a.c(a1.v.f19701E) == r8) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01f8, code lost:
    
        if (r0.f19655a.c(a1.v.f19697A) == r8) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02eb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0485 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0247  */
    /* JADX WARN: Type inference failed for: r14v1, types: [kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(androidx.compose.ui.node.LayoutNode r28, io.sentry.android.replay.viewhierarchy.g r29, boolean r30, io.sentry.m1 r31, io.sentry.ILogger r32) {
        /*
            Method dump skipped, instructions count: 1172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.viewhierarchy.b.b(androidx.compose.ui.node.LayoutNode, io.sentry.android.replay.viewhierarchy.g, boolean, io.sentry.m1, io.sentry.ILogger):void");
    }
}
