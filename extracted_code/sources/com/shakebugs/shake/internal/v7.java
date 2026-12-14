package com.shakebugs.shake.internal;

import Em.InterfaceC0301f;
import com.shakebugs.shake.internal.data.api.models.ApiChatMessage;
import com.shakebugs.shake.internal.data.api.models.FetchTicketsResponse;
import com.shakebugs.shake.internal.data.api.models.ReadTicketRequest;
import com.shakebugs.shake.internal.data.api.models.ReadTicketResponse;
import com.shakebugs.shake.internal.data.api.models.RegisterUserRequest;
import com.shakebugs.shake.internal.data.api.models.RegisterUserResponse;
import com.shakebugs.shake.internal.data.api.models.ReplyTicketRequest;
import com.shakebugs.shake.internal.data.api.models.UpdateUserRequest;
import com.shakebugs.shake.internal.data.api.models.UpdateUserResponse;
import com.shakebugs.shake.internal.domain.models.RemoteUrl;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006H'¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006H'¢\u0006\u0004\b\u0004\u0010\nJ!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\r0\b2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000bH'¢\u0006\u0004\b\t\u0010\u000eJ!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000bH'¢\u0006\u0004\b\u0004\u0010\u000eJ\u001f\u0010\u0004\u001a\u00020\u00112\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000fH§@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0012J#\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u0013H§@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0015J1\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00190\u00022\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u00132\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0017H§@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u001aJ)\u0010\u0004\u001a\u00020\u001d2\b\b\u0001\u0010\u0016\u001a\u00020\u00132\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u001bH§@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u001eJ'\u0010\u0004\u001a\u00020!2\b\b\u0001\u0010\u0016\u001a\u00020\u00132\b\b\u0001\u0010 \u001a\u00020\u001fH§@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\"J'\u0010\u0004\u001a\u00020$2\b\b\u0001\u0010\u0016\u001a\u00020\u00132\b\b\u0001\u0010 \u001a\u00020#H§@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010%\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lcom/shakebugs/shake/internal/v7;", "", "LEm/V;", "LGl/L;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/shakebugs/shake/internal/domain/models/ShakeReport;", "shakeReport", "LEm/f;", "b", "(Lcom/shakebugs/shake/internal/domain/models/ShakeReport;)LEm/f;", "LGl/x;", "filePart", "Lcom/shakebugs/shake/internal/domain/models/RemoteUrl;", "(LGl/x;)LEm/f;", "Lcom/shakebugs/shake/internal/data/api/models/RegisterUserRequest;", "registerUserRequest", "Lcom/shakebugs/shake/internal/data/api/models/RegisterUserResponse;", "(Lcom/shakebugs/shake/internal/data/api/models/RegisterUserRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "token", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userId", "Lcom/shakebugs/shake/internal/data/api/models/UpdateUserRequest;", "updateUserRequest", "Lcom/shakebugs/shake/internal/data/api/models/UpdateUserResponse;", "(Ljava/lang/String;Lcom/shakebugs/shake/internal/data/api/models/UpdateUserRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "lastSync", "Lcom/shakebugs/shake/internal/data/api/models/FetchTicketsResponse;", "(Ljava/lang/String;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/shakebugs/shake/internal/data/api/models/ReplyTicketRequest;", "body", "Lcom/shakebugs/shake/internal/data/api/models/ApiChatMessage;", "(Ljava/lang/String;Lcom/shakebugs/shake/internal/data/api/models/ReplyTicketRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/shakebugs/shake/internal/data/api/models/ReadTicketRequest;", "Lcom/shakebugs/shake/internal/data/api/models/ReadTicketResponse;", "(Ljava/lang/String;Lcom/shakebugs/shake/internal/data/api/models/ReadTicketRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public interface v7 {
    @Hm.l
    @Hm.o("/api/2.0/files/crash_report")
    InterfaceC0301f<Gl.L> a(@Hm.q Gl.x filePart);

    @Hm.o("/api/2.0/crash_reporting/apps")
    InterfaceC0301f<Gl.L> a(@Hm.a ShakeReport shakeReport);

    @Hm.o("/api/2.0/user_model/app_user")
    Object a(@Hm.a RegisterUserRequest registerUserRequest, Continuation<? super RegisterUserResponse> continuation);

    @Hm.o("/api/2.0/user_model/app_user/{userId}/tickets/read")
    Object a(@Hm.s("userId") String str, @Hm.a ReadTicketRequest readTicketRequest, Continuation<? super ReadTicketResponse> continuation);

    @Hm.o("/api/2.0/user_model/app_user/{userId}/tickets/reply")
    Object a(@Hm.s("userId") String str, @Hm.a ReplyTicketRequest replyTicketRequest, Continuation<? super ApiChatMessage> continuation);

    @Hm.o("/api/2.0/user_model/app_user/{id}")
    Object a(@Hm.s("id") String str, @Hm.a UpdateUserRequest updateUserRequest, Continuation<? super Em.V<UpdateUserResponse>> continuation);

    @Hm.f("/api/2.0/user_model/app_user/{userId}/tickets_sync")
    Object a(@Hm.s("userId") String str, @Hm.t("last_sync") Long l10, Continuation<? super FetchTicketsResponse> continuation);

    @Hm.b("/api/2.0/user_model/app_user")
    Object a(@Hm.t("device_token") String str, Continuation<? super Em.V<Gl.L>> continuation);

    @Hm.f("/api/2.0/issue_tracking/apps")
    Object a(Continuation<? super Em.V<Gl.L>> continuation);

    @Hm.l
    @Hm.o("/api/2.0/files")
    InterfaceC0301f<RemoteUrl> b(@Hm.q Gl.x filePart);

    @Hm.o("/api/2.0/issue_tracking/apps")
    InterfaceC0301f<Gl.L> b(@Hm.a ShakeReport shakeReport);
}
