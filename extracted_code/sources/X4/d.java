package X4;

import androidx.work.impl.WorkDatabase;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final WorkDatabase f18277a;

    public d(WorkDatabase workDatabase, int i10) {
        switch (i10) {
            case 1:
                this.f18277a = workDatabase;
                break;
            default:
                Intrinsics.d(workDatabase, "workDatabase");
                this.f18277a = workDatabase;
                break;
        }
    }
}
