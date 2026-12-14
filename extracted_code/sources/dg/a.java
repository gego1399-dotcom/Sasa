package Dg;

import com.shakebugs.shake.internal.p8;
import com.shakebugs.shake.report.ShakeReportData;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements ShakeReportData {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3551a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f3552b;

    public /* synthetic */ a(int i10, ArrayList arrayList) {
        this.f3551a = i10;
        this.f3552b = arrayList;
    }

    @Override // com.shakebugs.shake.report.ShakeReportData
    public final List attachedFiles() {
        List a2;
        switch (this.f3551a) {
            case 0:
                return this.f3552b;
            default:
                a2 = p8.a((ArrayList) this.f3552b);
                return a2;
        }
    }
}
