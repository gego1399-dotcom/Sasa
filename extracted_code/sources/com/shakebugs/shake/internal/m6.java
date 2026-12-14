package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.internal.domain.models.Ticket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class m6 {

    /* renamed from: a, reason: collision with root package name */
    private final r9 f40847a;

    public m6(r9 timeCalculator) {
        Intrinsics.d(timeCalculator, "timeCalculator");
        this.f40847a = timeCalculator;
    }

    public final Ticket a(ShakeReport report) {
        Intrinsics.d(report, "report");
        p9 a2 = this.f40847a.a(report.getIssueReportedTime());
        Ticket ticket = new Ticket(null, null, null, null, null, false, null, 127, null);
        ticket.setScreenshot(report.getLocalScreenshot());
        ticket.setTimeFrame(a2.toString());
        ticket.setTimestamp(report.getIssueReportedTime());
        ticket.setTitle(report.getTitle());
        ticket.setType("");
        return ticket;
    }

    public final List a(List reports) {
        int collectionSizeOrDefault;
        Intrinsics.d(reports, "reports");
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(reports, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = reports.iterator();
        while (it.hasNext()) {
            arrayList.add(a((ShakeReport) it.next()));
        }
        return arrayList;
    }
}
