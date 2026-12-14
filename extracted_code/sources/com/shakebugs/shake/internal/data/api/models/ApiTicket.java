package com.shakebugs.shake.internal.data.api.models;

import Ne.a;
import Ne.c;
import h1.AbstractC3533l;
import io.sentry.protocol.User;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JW\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR&\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006)"}, d2 = {"Lcom/shakebugs/shake/internal/data/api/models/ApiTicket;", "", User.JsonKeys.ID, "", "screenshot", "time", "title", "type", "messages", "", "Lcom/shakebugs/shake/internal/data/api/models/ApiChatMessage;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getMessages", "()Ljava/util/List;", "setMessages", "(Ljava/util/List;)V", "getScreenshot", "setScreenshot", "getTime", "setTime", "getTitle", "setTitle", "getType", "setType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ApiTicket {

    @a
    @c(User.JsonKeys.ID)
    private String id;

    @a
    @c("messages")
    private List<ApiChatMessage> messages;

    @a
    @c("screenshot_url")
    private String screenshot;

    @a
    @c("created")
    private String time;

    @a
    @c("title")
    private String title;

    @a
    @c("type")
    private String type;

    public ApiTicket() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ ApiTicket copy$default(ApiTicket apiTicket, String str, String str2, String str3, String str4, String str5, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = apiTicket.id;
        }
        if ((i10 & 2) != 0) {
            str2 = apiTicket.screenshot;
        }
        if ((i10 & 4) != 0) {
            str3 = apiTicket.time;
        }
        if ((i10 & 8) != 0) {
            str4 = apiTicket.title;
        }
        if ((i10 & 16) != 0) {
            str5 = apiTicket.type;
        }
        if ((i10 & 32) != 0) {
            list = apiTicket.messages;
        }
        String str6 = str5;
        List list2 = list;
        return apiTicket.copy(str, str2, str3, str4, str6, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getScreenshot() {
        return this.screenshot;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final List<ApiChatMessage> component6() {
        return this.messages;
    }

    public final ApiTicket copy(String id2, String screenshot, String time, String title, String type, List<ApiChatMessage> messages) {
        return new ApiTicket(id2, screenshot, time, title, type, messages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiTicket)) {
            return false;
        }
        ApiTicket apiTicket = (ApiTicket) other;
        return Intrinsics.areEqual(this.id, apiTicket.id) && Intrinsics.areEqual(this.screenshot, apiTicket.screenshot) && Intrinsics.areEqual(this.time, apiTicket.time) && Intrinsics.areEqual(this.title, apiTicket.title) && Intrinsics.areEqual(this.type, apiTicket.type) && Intrinsics.areEqual(this.messages, apiTicket.messages);
    }

    public final String getId() {
        return this.id;
    }

    public final List<ApiChatMessage> getMessages() {
        return this.messages;
    }

    public final String getScreenshot() {
        return this.screenshot;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.id;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.screenshot;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.time;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.type;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<ApiChatMessage> list = this.messages;
        return hashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setMessages(List<ApiChatMessage> list) {
        this.messages = list;
    }

    public final void setScreenshot(String str) {
        this.screenshot = str;
    }

    public final void setTime(String str) {
        this.time = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ApiTicket(id=");
        sb2.append(this.id);
        sb2.append(", screenshot=");
        sb2.append(this.screenshot);
        sb2.append(", time=");
        sb2.append(this.time);
        sb2.append(", title=");
        sb2.append(this.title);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", messages=");
        return AbstractC3533l.k(sb2, this.messages, ')');
    }

    public ApiTicket(String str, String str2, String str3, String str4, String str5, List<ApiChatMessage> list) {
        this.id = str;
        this.screenshot = str2;
        this.time = str3;
        this.title = str4;
        this.type = str5;
        this.messages = list;
    }

    public /* synthetic */ ApiTicket(String str, String str2, String str3, String str4, String str5, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : list);
    }
}
