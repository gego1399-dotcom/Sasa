package Fi;

import com.adjust.sdk.Constants;
import com.google.firebase.messaging.ServiceStarter;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class y implements Comparable {

    /* renamed from: c, reason: collision with root package name */
    public static final y f5258c;

    /* renamed from: d, reason: collision with root package name */
    public static final y f5259d;

    /* renamed from: e, reason: collision with root package name */
    public static final y f5260e;

    /* renamed from: f, reason: collision with root package name */
    public static final y f5261f;

    /* renamed from: g, reason: collision with root package name */
    public static final y f5262g;

    /* renamed from: h, reason: collision with root package name */
    public static final y f5263h;

    /* renamed from: a, reason: collision with root package name */
    public final int f5264a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5265b;

    static {
        int collectionSizeOrDefault;
        y yVar = new y(100, "Continue");
        y yVar2 = new y(101, "Switching Protocols");
        y yVar3 = new y(102, "Processing");
        y yVar4 = new y(200, "OK");
        y yVar5 = new y(201, "Created");
        y yVar6 = new y(202, "Accepted");
        y yVar7 = new y(203, "Non-Authoritative Information");
        y yVar8 = new y(204, "No Content");
        y yVar9 = new y(205, "Reset Content");
        y yVar10 = new y(206, "Partial Content");
        y yVar11 = new y(207, "Multi-Status");
        y yVar12 = new y(300, "Multiple Choices");
        y yVar13 = new y(301, "Moved Permanently");
        f5258c = yVar13;
        y yVar14 = new y(302, "Found");
        f5259d = yVar14;
        y yVar15 = new y(303, "See Other");
        f5260e = yVar15;
        y yVar16 = new y(304, "Not Modified");
        y yVar17 = new y(305, "Use Proxy");
        y yVar18 = new y(306, "Switch Proxy");
        y yVar19 = new y(307, "Temporary Redirect");
        f5261f = yVar19;
        y yVar20 = new y(308, "Permanent Redirect");
        f5262g = yVar20;
        y yVar21 = new y(Constants.MINIMAL_ERROR_STATUS_CODE, "Bad Request");
        y yVar22 = new y(401, "Unauthorized");
        y yVar23 = new y(402, "Payment Required");
        y yVar24 = new y(403, "Forbidden");
        y yVar25 = new y(404, "Not Found");
        f5263h = yVar25;
        List listOf = CollectionsKt.listOf(yVar, yVar2, yVar3, yVar4, yVar5, yVar6, yVar7, yVar8, yVar9, yVar10, yVar11, yVar12, yVar13, yVar14, yVar15, yVar16, yVar17, yVar18, yVar19, yVar20, yVar21, yVar22, yVar23, yVar24, yVar25, new y(405, "Method Not Allowed"), new y(406, "Not Acceptable"), new y(407, "Proxy Authentication Required"), new y(408, "Request Timeout"), new y(409, "Conflict"), new y(410, "Gone"), new y(411, "Length Required"), new y(412, "Precondition Failed"), new y(413, "Payload Too Large"), new y(414, "Request-URI Too Long"), new y(415, "Unsupported Media Type"), new y(416, "Requested Range Not Satisfiable"), new y(417, "Expectation Failed"), new y(422, "Unprocessable Entity"), new y(423, "Locked"), new y(424, "Failed Dependency"), new y(425, "Too Early"), new y(426, "Upgrade Required"), new y(429, "Too Many Requests"), new y(431, "Request Header Fields Too Large"), new y(ServiceStarter.ERROR_UNKNOWN, "Internal Server Error"), new y(501, "Not Implemented"), new y(502, "Bad Gateway"), new y(503, "Service Unavailable"), new y(504, "Gateway Timeout"), new y(505, "HTTP Version Not Supported"), new y(506, "Variant Also Negotiates"), new y(507, "Insufficient Storage"));
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(listOf, 10);
        int l10 = kotlin.collections.z.l(collectionSizeOrDefault);
        if (l10 < 16) {
            l10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
        for (Object obj : listOf) {
            linkedHashMap.put(Integer.valueOf(((y) obj).f5264a), obj);
        }
    }

    public y(int i10, String description) {
        Intrinsics.d(description, "description");
        this.f5264a = i10;
        this.f5265b = description;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        y other = (y) obj;
        Intrinsics.d(other, "other");
        return this.f5264a - other.f5264a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof y) && ((y) obj).f5264a == this.f5264a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5264a);
    }

    public final String toString() {
        return this.f5264a + ' ' + this.f5265b;
    }
}
