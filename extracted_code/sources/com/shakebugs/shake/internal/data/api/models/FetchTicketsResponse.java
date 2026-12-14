package com.shakebugs.shake.internal.data.api.models;

import Ne.a;
import Ne.c;
import h1.AbstractC3533l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR&\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/shakebugs/shake/internal/data/api/models/FetchTicketsResponse;", "", "participants", "", "Lcom/shakebugs/shake/internal/data/api/models/ApiChatParticipant;", "tickets", "Lcom/shakebugs/shake/internal/data/api/models/ApiTicket;", "(Ljava/util/List;Ljava/util/List;)V", "getParticipants", "()Ljava/util/List;", "setParticipants", "(Ljava/util/List;)V", "getTickets", "setTickets", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FetchTicketsResponse {

    @a
    @c("users")
    private List<ApiChatParticipant> participants;

    @a
    @c("tickets")
    private List<ApiTicket> tickets;

    /* JADX WARN: Multi-variable type inference failed */
    public FetchTicketsResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FetchTicketsResponse copy$default(FetchTicketsResponse fetchTicketsResponse, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = fetchTicketsResponse.participants;
        }
        if ((i10 & 2) != 0) {
            list2 = fetchTicketsResponse.tickets;
        }
        return fetchTicketsResponse.copy(list, list2);
    }

    public final List<ApiChatParticipant> component1() {
        return this.participants;
    }

    public final List<ApiTicket> component2() {
        return this.tickets;
    }

    public final FetchTicketsResponse copy(List<ApiChatParticipant> participants, List<ApiTicket> tickets) {
        return new FetchTicketsResponse(participants, tickets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchTicketsResponse)) {
            return false;
        }
        FetchTicketsResponse fetchTicketsResponse = (FetchTicketsResponse) other;
        return Intrinsics.areEqual(this.participants, fetchTicketsResponse.participants) && Intrinsics.areEqual(this.tickets, fetchTicketsResponse.tickets);
    }

    public final List<ApiChatParticipant> getParticipants() {
        return this.participants;
    }

    public final List<ApiTicket> getTickets() {
        return this.tickets;
    }

    public int hashCode() {
        List<ApiChatParticipant> list = this.participants;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ApiTicket> list2 = this.tickets;
        return hashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setParticipants(List<ApiChatParticipant> list) {
        this.participants = list;
    }

    public final void setTickets(List<ApiTicket> list) {
        this.tickets = list;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FetchTicketsResponse(participants=");
        sb2.append(this.participants);
        sb2.append(", tickets=");
        return AbstractC3533l.k(sb2, this.tickets, ')');
    }

    public FetchTicketsResponse(List<ApiChatParticipant> list, List<ApiTicket> list2) {
        this.participants = list;
        this.tickets = list2;
    }

    public /* synthetic */ FetchTicketsResponse(List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2);
    }
}
