package Na;

import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class G {

    /* renamed from: a, reason: collision with root package name */
    public TreeSet f10606a;

    public final synchronized void a(boolean z5) {
        TreeSet treeSet;
        if (!z5) {
            try {
                TreeSet treeSet2 = this.f10606a;
                if (treeSet2 != null) {
                    if (!Intrinsics.areEqual(Boolean.valueOf(treeSet2.isEmpty()), Boolean.FALSE)) {
                    }
                    treeSet = this.f10606a;
                    if (treeSet != null || treeSet.isEmpty()) {
                        e();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f10606a = H.a(this);
        treeSet = this.f10606a;
        if (treeSet != null) {
        }
        e();
    }

    public abstract String b();

    public abstract String c();

    public String d() {
        return "id_token,token,signed_request,graph_domain";
    }

    public void e() {
    }
}
