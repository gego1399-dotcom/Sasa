package com.braze.models.response;

import Rh.C;
import com.braze.managers.d1;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.support.JsonUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class g extends a {

    /* renamed from: c, reason: collision with root package name */
    public final JSONObject f24901c;

    /* renamed from: d, reason: collision with root package name */
    public final d f24902d;

    /* renamed from: e, reason: collision with root package name */
    public final i f24903e;

    /* renamed from: f, reason: collision with root package name */
    public final c f24904f;

    /* renamed from: g, reason: collision with root package name */
    public final InAppMessageBase f24905g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f24906h;

    /* renamed from: i, reason: collision with root package name */
    public final m f24907i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f24908j;

    /* renamed from: k, reason: collision with root package name */
    public final JSONArray f24909k;

    /* renamed from: l, reason: collision with root package name */
    public final String f24910l;
    public final String m;
    public final String n;

    /* renamed from: o, reason: collision with root package name */
    public final long f24911o;

    /* renamed from: p, reason: collision with root package name */
    public final JSONObject f24912p;

    /* renamed from: q, reason: collision with root package name */
    public final d1 f24913q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g(com.braze.requests.n r13, com.braze.communication.d r14, com.braze.managers.r r15) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.models.response.g.<init>(com.braze.requests.n, com.braze.communication.d, com.braze.managers.r):void");
    }

    public static final String a(g gVar) {
        return "Encountered Exception processing Content Cards response: " + gVar.f24901c;
    }

    public static final String b(g gVar) {
        return C.j(gVar.f24906h.size(), "Found ", " triggered actions in server response.");
    }

    public static final String a(JSONObject jSONObject) {
        return C.p("Got server config: ", JsonUtils.getPrettyPrintedString(jSONObject));
    }

    public static final String b(JSONObject jSONObject) {
        return "Encountered Exception processing server config: " + jSONObject;
    }
}
