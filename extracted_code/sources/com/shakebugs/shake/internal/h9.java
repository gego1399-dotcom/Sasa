package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.Ticket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class h9 {
    public final List a(List tickets, Function1 function1) {
        int collectionSizeOrDefault;
        Intrinsics.d(tickets, "tickets");
        Function1 onPressed = function1;
        Intrinsics.d(onPressed, "onPressed");
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(tickets, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = tickets.iterator();
        while (it.hasNext()) {
            Ticket ticket = (Ticket) it.next();
            String id2 = ticket.getId();
            if (id2 == null) {
                id2 = "";
            }
            String title = ticket.getTitle();
            if (title == null) {
                title = "";
            }
            String type = ticket.getType();
            if (type == null) {
                type = "";
            }
            String timeFrame = ticket.getTimeFrame();
            arrayList.add(new g9(id2, title, type, timeFrame != null ? timeFrame : "", ticket.getScreenshot(), ticket.getRead(), onPressed, 0, null, 384, null));
            onPressed = function1;
        }
        return arrayList;
    }
}
