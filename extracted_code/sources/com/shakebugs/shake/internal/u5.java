package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.Ticket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class u5 {
    public final List a(List tickets) {
        int collectionSizeOrDefault;
        Intrinsics.d(tickets, "tickets");
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(tickets, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = tickets.iterator();
        while (it.hasNext()) {
            Ticket ticket = (Ticket) it.next();
            String title = ticket.getTitle();
            String str = "";
            if (title == null) {
                title = "";
            }
            String timeFrame = ticket.getTimeFrame();
            if (timeFrame != null) {
                str = timeFrame;
            }
            arrayList.add(new t5(title, str, ticket.getScreenshot(), 0, null, 24, null));
        }
        return arrayList;
    }
}
