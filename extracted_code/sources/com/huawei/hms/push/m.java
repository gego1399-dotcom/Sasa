package com.huawei.hms.push;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.log.HMSLog;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class m {

    /* renamed from: B, reason: collision with root package name */
    private int f34890B;

    /* renamed from: D, reason: collision with root package name */
    private String f34892D;

    /* renamed from: b, reason: collision with root package name */
    private int f34896b;

    /* renamed from: c, reason: collision with root package name */
    private String f34897c;

    /* renamed from: d, reason: collision with root package name */
    private String f34898d;

    /* renamed from: l, reason: collision with root package name */
    private String f34906l;
    private String m;
    private String n;

    /* renamed from: o, reason: collision with root package name */
    private String f34907o;

    /* renamed from: p, reason: collision with root package name */
    private String f34908p;

    /* renamed from: r, reason: collision with root package name */
    private String f34910r;

    /* renamed from: s, reason: collision with root package name */
    private String f34911s;

    /* renamed from: z, reason: collision with root package name */
    private String f34917z;

    /* renamed from: a, reason: collision with root package name */
    private String f34895a = "";

    /* renamed from: e, reason: collision with root package name */
    private String f34899e = "";

    /* renamed from: f, reason: collision with root package name */
    private String f34900f = "";

    /* renamed from: g, reason: collision with root package name */
    private String f34901g = "";

    /* renamed from: h, reason: collision with root package name */
    private String f34902h = "";

    /* renamed from: i, reason: collision with root package name */
    private String f34903i = "";

    /* renamed from: j, reason: collision with root package name */
    private String f34904j = "";

    /* renamed from: k, reason: collision with root package name */
    private String f34905k = "";

    /* renamed from: q, reason: collision with root package name */
    private String f34909q = "";

    /* renamed from: t, reason: collision with root package name */
    private int f34912t = i.STYLE_DEFAULT.ordinal();
    private String u = "";

    /* renamed from: v, reason: collision with root package name */
    private String f34913v = "";

    /* renamed from: w, reason: collision with root package name */
    private String f34914w = "";

    /* renamed from: x, reason: collision with root package name */
    private int f34915x = 0;

    /* renamed from: y, reason: collision with root package name */
    private int f34916y = 0;

    /* renamed from: A, reason: collision with root package name */
    private String f34889A = "";

    /* renamed from: C, reason: collision with root package name */
    private String f34891C = "";

    /* renamed from: E, reason: collision with root package name */
    private String f34893E = "";

    /* renamed from: F, reason: collision with root package name */
    private String f34894F = "";

    public m(byte[] bArr, byte[] bArr2) {
        Charset charset = k.f34887a;
        this.f34910r = new String(bArr, charset);
        this.f34911s = new String(bArr2, charset);
    }

    private JSONObject a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(RemoteMessageConst.MessageBody.MSG_CONTENT, jSONObject);
        jSONObject2.put("group", this.f34895a);
        jSONObject2.put("tag", this.f34889A);
        jSONObject2.put(RemoteMessageConst.Notification.AUTO_CANCEL, this.f34915x);
        jSONObject2.put(RemoteMessageConst.Notification.VISIBILITY, this.f34916y);
        jSONObject2.put(RemoteMessageConst.Notification.WHEN, this.f34917z);
        return jSONObject2;
    }

    private JSONObject b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("cmd", this.f34901g);
        jSONObject2.put(RemoteMessageConst.Notification.CONTENT, this.f34902h);
        jSONObject2.put(RemoteMessageConst.Notification.NOTIFY_ICON, this.f34903i);
        jSONObject2.put(RemoteMessageConst.Notification.NOTIFY_TITLE, this.f34904j);
        jSONObject2.put("notifySummary", this.f34905k);
        jSONObject2.put(RemoteMessageConst.MessageBody.PARAM, jSONObject);
        return jSONObject2;
    }

    private void c(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("ap")) {
            String string = jSONObject.getString("ap");
            StringBuilder sb2 = new StringBuilder();
            if (TextUtils.isEmpty(string) || string.length() >= 48) {
                this.f34898d = string.substring(0, 48);
                return;
            }
            int length = 48 - string.length();
            for (int i10 = 0; i10 < length; i10++) {
                sb2.append("0");
            }
            sb2.append(string);
            this.f34898d = sb2.toString();
        }
    }

    private boolean d(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.has(RemoteMessageConst.Notification.CLICK_ACTION)) {
            this.m = jSONObject.getString(RemoteMessageConst.Notification.CLICK_ACTION);
        }
        if (jSONObject.has(RemoteMessageConst.Notification.INTENT_URI)) {
            this.f34897c = jSONObject.getString(RemoteMessageConst.Notification.INTENT_URI);
        }
        if (jSONObject.has("appPackageName")) {
            this.f34906l = jSONObject.getString("appPackageName");
            return true;
        }
        HMSLog.d("PushSelfShowLog", "appPackageName is null");
        return false;
    }

    private boolean e(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has(RemoteMessageConst.MSGID)) {
            HMSLog.i("PushSelfShowLog", "msgId == null");
            return false;
        }
        Object obj = jSONObject.get(RemoteMessageConst.MSGID);
        if (obj instanceof String) {
            this.f34899e = (String) obj;
            return true;
        }
        if (!(obj instanceof Integer)) {
            return true;
        }
        this.f34899e = String.valueOf(((Integer) obj).intValue());
        return true;
    }

    private boolean f(JSONObject jSONObject) {
        HMSLog.d("PushSelfShowLog", "enter parseNotifyParam");
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.NOTIFY_DETAIL);
            if (jSONObject2.has("style")) {
                this.f34912t = jSONObject2.getInt("style");
            }
            this.u = jSONObject2.optString("bigTitle");
            this.f34913v = jSONObject2.optString("bigContent");
            this.f34893E = jSONObject2.optString("icon");
            return true;
        } catch (JSONException e10) {
            HMSLog.i("PushSelfShowLog", e10.toString());
            return false;
        }
    }

    private void g(JSONObject jSONObject) {
        this.f34895a = jSONObject.optString("group");
        HMSLog.d("PushSelfShowLog", "NOTIFY_GROUP:" + this.f34895a);
        this.f34915x = jSONObject.optInt(RemoteMessageConst.Notification.AUTO_CANCEL, 1);
        HMSLog.d("PushSelfShowLog", "autoCancel: " + this.f34915x);
        this.f34916y = jSONObject.optInt(RemoteMessageConst.Notification.VISIBILITY, 0);
        this.f34917z = jSONObject.optString(RemoteMessageConst.Notification.WHEN);
        this.f34889A = jSONObject.optString("tag");
    }

    private boolean h(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.PARAM);
            if (jSONObject2.has("autoClear")) {
                this.f34896b = jSONObject2.getInt("autoClear");
            } else {
                this.f34896b = 0;
            }
            if (!"app".equals(this.f34901g) && !"cosa".equals(this.f34901g)) {
                if ("url".equals(this.f34901g)) {
                    k(jSONObject2);
                    return true;
                }
                if (!"rp".equals(this.f34901g)) {
                    return true;
                }
                j(jSONObject2);
                return true;
            }
            d(jSONObject2);
            return true;
        } catch (Exception e10) {
            HMSLog.e("PushSelfShowLog", "ParseParam error ", e10);
            return false;
        }
    }

    private boolean i(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has(RemoteMessageConst.MessageBody.PS_CONTENT)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.PS_CONTENT);
            this.f34901g = jSONObject2.getString("cmd");
            this.f34902h = jSONObject2.optString(RemoteMessageConst.Notification.CONTENT);
            this.f34903i = jSONObject2.optString(RemoteMessageConst.Notification.NOTIFY_ICON);
            this.f34904j = jSONObject2.optString(RemoteMessageConst.Notification.NOTIFY_TITLE);
            this.f34905k = jSONObject2.optString("notifySummary");
            this.f34892D = jSONObject2.optString(RemoteMessageConst.Notification.TICKER);
            if ((!jSONObject2.has(RemoteMessageConst.MessageBody.NOTIFY_DETAIL) || f(jSONObject2)) && jSONObject2.has(RemoteMessageConst.MessageBody.PARAM)) {
                return h(jSONObject2);
            }
        }
        return false;
    }

    private boolean j(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.has("appPackageName")) {
            this.f34906l = jSONObject.getString("appPackageName");
        }
        if (!jSONObject.has("rpt") || !jSONObject.has("rpl")) {
            HMSLog.d("PushSelfShowLog", "rpl or rpt is null");
            return false;
        }
        this.f34907o = jSONObject.getString("rpl");
        this.f34908p = jSONObject.getString("rpt");
        if (!jSONObject.has("rpct")) {
            return true;
        }
        this.f34909q = jSONObject.getString("rpct");
        return true;
    }

    private boolean k(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (!jSONObject.has("url")) {
            HMSLog.d("PushSelfShowLog", "url is null");
            return false;
        }
        this.n = jSONObject.getString("url");
        if (jSONObject.has("appPackageName")) {
            this.f34906l = jSONObject.getString("appPackageName");
        }
        if (!jSONObject.has("rpt") || !jSONObject.has("rpl")) {
            return true;
        }
        this.f34907o = jSONObject.getString("rpl");
        this.f34908p = jSONObject.getString("rpt");
        if (!jSONObject.has("rpct")) {
            return true;
        }
        this.f34909q = jSONObject.getString("rpct");
        return true;
    }

    private JSONObject r() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("style", this.f34912t);
        jSONObject.put("bigTitle", this.u);
        jSONObject.put("bigContent", this.f34913v);
        jSONObject.put("bigPic", this.f34914w);
        return jSONObject;
    }

    private JSONObject v() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("autoClear", this.f34896b);
        jSONObject.put("url", this.n);
        jSONObject.put("rpl", this.f34907o);
        jSONObject.put("rpt", this.f34908p);
        jSONObject.put("rpct", this.f34909q);
        jSONObject.put("appPackageName", this.f34906l);
        jSONObject.put(RemoteMessageConst.Notification.CLICK_ACTION, this.m);
        jSONObject.put(RemoteMessageConst.Notification.INTENT_URI, this.f34897c);
        return jSONObject;
    }

    public String l() {
        return this.f34895a;
    }

    public String m() {
        return this.f34893E;
    }

    public String n() {
        return this.f34897c;
    }

    public byte[] o() {
        try {
            return a(a(b(v()), r())).toString().getBytes(k.f34887a);
        } catch (JSONException e10) {
            HMSLog.e("PushSelfShowLog", "getMsgData failed JSONException:", e10);
            return new byte[0];
        }
    }

    public String p() {
        HMSLog.d("PushSelfShowLog", "msgId =" + this.f34899e);
        return this.f34899e;
    }

    public String q() {
        return this.f34889A;
    }

    public int s() {
        return this.f34890B;
    }

    public String t() {
        return this.f34905k;
    }

    public String u() {
        return this.f34904j;
    }

    public int w() {
        return this.f34912t;
    }

    public String x() {
        return this.f34892D;
    }

    public byte[] y() {
        return this.f34911s.getBytes(k.f34887a);
    }

    public boolean z() {
        try {
            if (TextUtils.isEmpty(this.f34910r)) {
                HMSLog.d("PushSelfShowLog", "msg is null");
                return false;
            }
            JSONObject jSONObject = new JSONObject(this.f34910r);
            g(jSONObject);
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.MSG_CONTENT);
            if (!e(jSONObject2)) {
                return false;
            }
            this.f34900f = jSONObject2.optString("dispPkgName");
            c(jSONObject2);
            this.f34890B = jSONObject2.optInt(RemoteMessageConst.Notification.NOTIFY_ID, -1);
            this.f34891C = jSONObject2.optString("data");
            this.f34894F = jSONObject2.optString(RemoteMessageConst.ANALYTIC_INFO);
            return i(jSONObject2);
        } catch (JSONException unused) {
            HMSLog.d("PushSelfShowLog", "parse message exception.");
            return false;
        } catch (Exception e10) {
            HMSLog.d("PushSelfShowLog", e10.toString());
            return false;
        }
    }

    private JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("dispPkgName", this.f34900f);
        jSONObject3.put(RemoteMessageConst.MSGID, this.f34899e);
        jSONObject3.put("ap", this.f34898d);
        jSONObject3.put(RemoteMessageConst.Notification.NOTIFY_ID, this.f34890B);
        jSONObject3.put(RemoteMessageConst.MessageBody.PS_CONTENT, jSONObject);
        jSONObject3.put(RemoteMessageConst.MessageBody.NOTIFY_DETAIL, jSONObject2);
        jSONObject3.put(RemoteMessageConst.Notification.TICKER, this.f34892D);
        jSONObject3.put("data", this.f34891C);
        return jSONObject3;
    }

    public String b() {
        return this.f34894F;
    }

    public String d() {
        return this.f34906l;
    }

    public String g() {
        return this.f34913v;
    }

    public int e() {
        return this.f34915x;
    }

    public int f() {
        return this.f34896b;
    }

    public String j() {
        return this.f34902h;
    }

    public String c() {
        return this.f34898d;
    }

    public String k() {
        return this.f34900f;
    }

    public String h() {
        return this.u;
    }

    public String i() {
        return this.f34901g;
    }

    public String a() {
        return this.m;
    }

    public void a(int i10) {
        this.f34890B = i10;
    }
}
