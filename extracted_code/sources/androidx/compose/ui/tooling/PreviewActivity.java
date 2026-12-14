package androidx.compose.ui.tooling;

import e.n;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/tooling/PreviewActivity;", "Le/n;", "<init>", "()V", "ui-tooling"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PreviewActivity extends n {
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0077, code lost:
    
        r5 = null;
     */
    @Override // e.n, E1.AbstractActivityC0268h, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r9) {
        /*
            r8 = this;
            super.onCreate(r9)
            android.content.pm.ApplicationInfo r9 = r8.getApplicationInfo()
            int r9 = r9.flags
            r9 = r9 & 2
            if (r9 != 0) goto L11
            r8.finish()
            return
        L11:
            android.content.Intent r9 = r8.getIntent()
            if (r9 == 0) goto Lca
            java.lang.String r0 = "composable"
            java.lang.String r9 = r9.getStringExtra(r0)
            if (r9 == 0) goto Lca
            r0 = 46
            java.lang.String r1 = kotlin.text.StringsKt.c2(r9, r0)
            java.lang.String r9 = kotlin.text.StringsKt.Y1(r0, r9, r9)
            android.content.Intent r0 = r8.getIntent()
            java.lang.String r2 = "parameterProviderClassName"
            java.lang.String r0 = r0.getStringExtra(r2)
            r2 = 1
            if (r0 == 0) goto Lb9
            r3 = 0
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.ClassNotFoundException -> L3c
            goto L56
        L3c:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Unable to find PreviewProvider '"
            r5.<init>(r6)
            r5.append(r0)
            r0 = 39
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            java.lang.String r5 = "PreviewLogger"
            android.util.Log.e(r5, r0, r4)
            r0 = r3
        L56:
            android.content.Intent r4 = r8.getIntent()
            java.lang.String r5 = "parameterProviderIndex"
            r6 = -1
            r4.getIntExtra(r5, r6)
            r4 = 0
            if (r0 == 0) goto La5
            java.lang.reflect.Constructor[] r9 = r0.getConstructors()     // Catch: Jj.a -> L9d
            int r0 = r9.length     // Catch: Jj.a -> L9d
            r5 = r3
            r1 = r4
        L6a:
            if (r4 >= r0) goto L7e
            r6 = r9[r4]     // Catch: Jj.a -> L9d
            java.lang.Class[] r7 = r6.getParameterTypes()     // Catch: Jj.a -> L9d
            int r7 = r7.length     // Catch: Jj.a -> L9d
            if (r7 != 0) goto L7b
            if (r1 == 0) goto L79
        L77:
            r5 = r3
            goto L81
        L79:
            r1 = r2
            r5 = r6
        L7b:
            int r4 = r4 + 1
            goto L6a
        L7e:
            if (r1 != 0) goto L81
            goto L77
        L81:
            if (r5 == 0) goto L95
            r5.setAccessible(r2)     // Catch: Jj.a -> L9d
            java.lang.Object r9 = r5.newInstance(r3)     // Catch: Jj.a -> L9d
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.tooling.preview.PreviewParameterProvider<*>"
            kotlin.jvm.internal.Intrinsics.b(r9, r0)     // Catch: Jj.a -> L9d
            java.lang.ClassCastException r9 = new java.lang.ClassCastException     // Catch: Jj.a -> L9d
            r9.<init>()     // Catch: Jj.a -> L9d
            throw r9     // Catch: Jj.a -> L9d
        L95:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException     // Catch: Jj.a -> L9d
            java.lang.String r0 = "PreviewParameterProvider constructor can not have parameters"
            r9.<init>(r0)     // Catch: Jj.a -> L9d
            throw r9     // Catch: Jj.a -> L9d
        L9d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Deploying Compose Previews with PreviewParameterProvider arguments requires adding a dependency to the kotlin-reflect library.\nConsider adding 'debugImplementation \"org.jetbrains.kotlin:kotlin-reflect:$kotlin_version\"' to the module's build.gradle."
            r9.<init>(r0)
            throw r9
        La5:
            java.lang.Object[] r0 = new java.lang.Object[r4]
            U.i r3 = new U.i
            r4 = 1
            r3.<init>(r1, r9, r0, r4)
            p0.b r9 = new p0.b
            r0 = -1901447514(0xffffffff8eaa36a6, float:-4.196086E-30)
            r9.<init>(r2, r0, r3)
            f.AbstractC3225a.a(r8, r9)
            return
        Lb9:
            L.n r0 = new L.n
            r3 = 3
            r0.<init>(r3, r1, r9)
            p0.b r9 = new p0.b
            r1 = -840626948(0xffffffffcde50cfc, float:-4.80354176E8)
            r9.<init>(r2, r1, r0)
            f.AbstractC3225a.a(r8, r9)
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.tooling.PreviewActivity.onCreate(android.os.Bundle):void");
    }
}
