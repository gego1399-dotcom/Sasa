package b2;

import Gl.C0418o;
import java.io.File;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: b2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1450m extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22771c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1432E f22772d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1450m(C1432E c1432e, int i10) {
        super(0);
        this.f22771c = i10;
        this.f22772d = c1432e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f22771c) {
            case 0:
                return ((L) this.f22772d.f22652j.getValue()).f22678c;
            default:
                C1436I c1436i = this.f22772d.f22643a;
                File canonicalFile = ((File) c1436i.f22666c.invoke()).getCanonicalFile();
                synchronized (C1436I.f22663e) {
                    String path = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = C1436I.f22662d;
                    if (linkedHashSet.contains(path)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + path + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    Intrinsics.c(path, "path");
                    linkedHashSet.add(path);
                }
                return new L(canonicalFile, c1436i.f22664a, (Q) c1436i.f22665b.invoke(canonicalFile), new C0418o(6, canonicalFile));
        }
    }
}
