package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.data.api.models.ApiChatMessage;
import com.shakebugs.shake.internal.data.api.models.ApiChatParticipant;
import com.shakebugs.shake.internal.data.api.models.ApiTicket;
import com.shakebugs.shake.internal.data.db.models.DbChatMessage;
import com.shakebugs.shake.internal.data.db.models.DbChatParticipant;
import com.shakebugs.shake.internal.data.db.models.DbTicket;
import com.shakebugs.shake.internal.domain.models.ChatMessage;
import com.shakebugs.shake.internal.domain.models.ChatParticipant;
import com.shakebugs.shake.internal.domain.models.Ticket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class j9 {

    /* renamed from: a, reason: collision with root package name */
    private final r9 f40740a;

    public j9(r9 timeCalculator) {
        Intrinsics.d(timeCalculator, "timeCalculator");
        this.f40740a = timeCalculator;
    }

    private final String c(ApiTicket apiTicket) {
        Object obj;
        String created;
        List<ApiChatMessage> messages = apiTicket.getMessages();
        if (messages != null) {
            Iterator<T> it = messages.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    String created2 = ((ApiChatMessage) next).getCreated();
                    if (created2 == null) {
                        created2 = "";
                    }
                    do {
                        Object next2 = it.next();
                        String created3 = ((ApiChatMessage) next2).getCreated();
                        if (created3 == null) {
                            created3 = "";
                        }
                        if (created2.compareTo(created3) < 0) {
                            next = next2;
                            created2 = created3;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            ApiChatMessage apiChatMessage = (ApiChatMessage) obj;
            if (apiChatMessage != null && (created = apiChatMessage.getCreated()) != null) {
                return created;
            }
        }
        String time = apiTicket.getTime();
        return time == null ? "" : time;
    }

    private final String d(ApiTicket apiTicket) {
        String screenshot = apiTicket.getScreenshot();
        if (screenshot == null || !StringsKt.w1(screenshot, "screenshot_not_available", false)) {
            return apiTicket.getScreenshot();
        }
        return null;
    }

    public final Ticket a(DbTicket dbTicket) {
        Intrinsics.d(dbTicket, "dbTicket");
        p9 a2 = this.f40740a.a(dbTicket.getLastActivity());
        Ticket ticket = new Ticket(null, null, null, null, null, false, null, 127, null);
        ticket.setId(dbTicket.getId());
        ticket.setScreenshot(dbTicket.getScreenshot());
        ticket.setTimeFrame(a2.toString());
        ticket.setTimestamp(dbTicket.getTime());
        ticket.setTitle(dbTicket.getTitle());
        ticket.setType(dbTicket.getType());
        return ticket;
    }

    public final DbTicket b(ApiTicket apiTicket) {
        Intrinsics.d(apiTicket, "apiTicket");
        String d7 = d(apiTicket);
        String c2 = c(apiTicket);
        DbTicket dbTicket = new DbTicket(null, null, null, null, null, null, 0, 127, null);
        dbTicket.setId(apiTicket.getId());
        dbTicket.setScreenshot(d7);
        dbTicket.setTime(apiTicket.getTime());
        dbTicket.setTitle(apiTicket.getTitle());
        dbTicket.setType(apiTicket.getType());
        dbTicket.setLastActivity(c2);
        dbTicket.setSyncedRead(1);
        return dbTicket;
    }

    public final List e(List dbChatParticipants) {
        int collectionSizeOrDefault;
        Intrinsics.d(dbChatParticipants, "dbChatParticipants");
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(dbChatParticipants, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = dbChatParticipants.iterator();
        while (it.hasNext()) {
            arrayList.add(a((DbChatParticipant) it.next()));
        }
        return arrayList;
    }

    public final List f(List dbTickets) {
        int collectionSizeOrDefault;
        Intrinsics.d(dbTickets, "dbTickets");
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(dbTickets, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = dbTickets.iterator();
        while (it.hasNext()) {
            arrayList.add(a((DbTicket) it.next()));
        }
        return arrayList;
    }

    public final List d(List dbChatMessages) {
        int collectionSizeOrDefault;
        Intrinsics.d(dbChatMessages, "dbChatMessages");
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(dbChatMessages, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = dbChatMessages.iterator();
        while (it.hasNext()) {
            arrayList.add(a((DbChatMessage) it.next()));
        }
        return arrayList;
    }

    public final DbChatMessage a(ApiChatMessage apiChatMessage, String ticket) {
        Intrinsics.d(apiChatMessage, "apiChatMessage");
        Intrinsics.d(ticket, "ticket");
        DbChatMessage dbChatMessage = new DbChatMessage(null, null, 0, 0, 0, null, null, null, 255, null);
        dbChatMessage.setId(apiChatMessage.getId());
        dbChatMessage.setBody(apiChatMessage.getMessage());
        dbChatMessage.setSynced(1);
        dbChatMessage.setRead(Boolean.compare(apiChatMessage.isRead(), false));
        dbChatMessage.setTicketId(ticket);
        dbChatMessage.setTimestamp(apiChatMessage.getCreated());
        dbChatMessage.setSenderId(apiChatMessage.getUserId());
        return dbChatMessage;
    }

    public final List b(List apiTickets) {
        Intrinsics.d(apiTickets, "apiTickets");
        ArrayList arrayList = new ArrayList();
        Iterator it = apiTickets.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, a((ApiTicket) it.next()));
        }
        return arrayList;
    }

    public final List c(List apiTickets) {
        int collectionSizeOrDefault;
        Intrinsics.d(apiTickets, "apiTickets");
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(apiTickets, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = apiTickets.iterator();
        while (it.hasNext()) {
            arrayList.add(b((ApiTicket) it.next()));
        }
        return arrayList;
    }

    public final ChatMessage a(DbChatMessage dbTicket) {
        Intrinsics.d(dbTicket, "dbTicket");
        ChatMessage chatMessage = new ChatMessage(null, null, null, null, null, null, null, null, 255, null);
        chatMessage.setId(dbTicket.getId());
        chatMessage.setBody(dbTicket.getBody());
        chatMessage.setSynced(Boolean.valueOf(dbTicket.getSynced() == 1));
        chatMessage.setFailed(Boolean.valueOf(dbTicket.getFailed() == 1));
        chatMessage.setTicketId(dbTicket.getTicketId());
        chatMessage.setTimestamp(dbTicket.getTimestamp());
        chatMessage.setSenderId(dbTicket.getSenderId());
        chatMessage.setRead(Boolean.valueOf(dbTicket.getRead() == 1));
        return chatMessage;
    }

    public final DbChatParticipant a(ApiChatParticipant apiChatParticipant) {
        Intrinsics.d(apiChatParticipant, "apiChatParticipant");
        DbChatParticipant dbChatParticipant = new DbChatParticipant(null, null, null, 7, null);
        dbChatParticipant.setId(apiChatParticipant.getId());
        dbChatParticipant.setName(apiChatParticipant.getName());
        dbChatParticipant.setRole(apiChatParticipant.getRole());
        return dbChatParticipant;
    }

    public final ChatParticipant a(DbChatParticipant dbChatParticipant) {
        Intrinsics.d(dbChatParticipant, "dbChatParticipant");
        ChatParticipant chatParticipant = new ChatParticipant(null, null, null, 7, null);
        chatParticipant.setId(dbChatParticipant.getId());
        chatParticipant.setName(dbChatParticipant.getName());
        chatParticipant.setRole(dbChatParticipant.getRole());
        return chatParticipant;
    }

    public final List a(ApiTicket apiTicket) {
        int collectionSizeOrDefault;
        Intrinsics.d(apiTicket, "apiTicket");
        List<ApiChatMessage> messages = apiTicket.getMessages();
        if (messages == null) {
            messages = CollectionsKt.emptyList();
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(messages, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (ApiChatMessage apiChatMessage : messages) {
            String id2 = apiTicket.getId();
            if (id2 == null) {
                id2 = "";
            }
            arrayList.add(a(apiChatMessage, id2));
        }
        return arrayList;
    }

    public final List a(List apiChatParticipants) {
        int collectionSizeOrDefault;
        Intrinsics.d(apiChatParticipants, "apiChatParticipants");
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(apiChatParticipants, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = apiChatParticipants.iterator();
        while (it.hasNext()) {
            arrayList.add(a((ApiChatParticipant) it.next()));
        }
        return arrayList;
    }
}
