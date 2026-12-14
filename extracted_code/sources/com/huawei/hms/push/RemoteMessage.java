package com.huawei.hms.push;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.utils.DateUtil;
import com.huawei.hms.push.utils.JsonUtil;
import com.huawei.hms.support.api.push.PushException;
import com.huawei.hms.support.log.HMSLog;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RemoteMessage implements Parcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR;
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_NORMAL = 2;
    public static final int PRIORITY_UNKNOWN = 0;

    /* renamed from: c, reason: collision with root package name */
    private static final String[] f34840c;

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f34841d;

    /* renamed from: e, reason: collision with root package name */
    private static final long[] f34842e;

    /* renamed from: f, reason: collision with root package name */
    private static final HashMap<String, Object> f34843f;

    /* renamed from: g, reason: collision with root package name */
    private static final HashMap<String, Object> f34844g;

    /* renamed from: h, reason: collision with root package name */
    private static final HashMap<String, Object> f34845h;

    /* renamed from: i, reason: collision with root package name */
    private static final HashMap<String, Object> f34846i;

    /* renamed from: j, reason: collision with root package name */
    private static final HashMap<String, Object> f34847j;

    /* renamed from: a, reason: collision with root package name */
    private Bundle f34848a;

    /* renamed from: b, reason: collision with root package name */
    private Notification f34849b;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private final Bundle f34850a;

        /* renamed from: b, reason: collision with root package name */
        private final Map<String, String> f34851b;

        public Builder(String str) {
            Bundle bundle = new Bundle();
            this.f34850a = bundle;
            this.f34851b = new HashMap();
            bundle.putString(RemoteMessageConst.TO, str);
        }

        public Builder addData(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("add data failed, key is null.");
            }
            this.f34851b.put(str, str2);
            return this;
        }

        public RemoteMessage build() {
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, String> entry : this.f34851b.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                try {
                    String jSONObject2 = jSONObject.toString();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(RemoteMessageConst.COLLAPSE_KEY, this.f34850a.getString(RemoteMessageConst.COLLAPSE_KEY));
                    jSONObject3.put(RemoteMessageConst.TTL, this.f34850a.getInt(RemoteMessageConst.TTL));
                    jSONObject3.put(RemoteMessageConst.SEND_MODE, this.f34850a.getInt(RemoteMessageConst.SEND_MODE));
                    jSONObject3.put(RemoteMessageConst.RECEIPT_MODE, this.f34850a.getInt(RemoteMessageConst.RECEIPT_MODE));
                    JSONObject jSONObject4 = new JSONObject();
                    if (jSONObject.length() != 0) {
                        jSONObject4.put("data", jSONObject2);
                    }
                    jSONObject4.put(RemoteMessageConst.MSGID, this.f34850a.getString(RemoteMessageConst.MSGID));
                    jSONObject3.put(RemoteMessageConst.MessageBody.MSG_CONTENT, jSONObject4);
                    bundle.putByteArray(RemoteMessageConst.MSGBODY, jSONObject3.toString().getBytes(k.f34887a));
                    bundle.putString(RemoteMessageConst.TO, this.f34850a.getString(RemoteMessageConst.TO));
                    bundle.putString(RemoteMessageConst.MSGTYPE, this.f34850a.getString(RemoteMessageConst.MSGTYPE));
                    return new RemoteMessage(bundle);
                } catch (JSONException unused) {
                    HMSLog.w("RemoteMessage", "JSONException: parse message body failed.");
                    throw new PushException(PushException.EXCEPTION_SEND_FAILED);
                }
            } catch (JSONException unused2) {
                HMSLog.w("RemoteMessage", "JSONException: parse data to json failed.");
                throw new PushException(PushException.EXCEPTION_SEND_FAILED);
            }
        }

        public Builder clearData() {
            this.f34851b.clear();
            return this;
        }

        public Builder setCollapseKey(String str) {
            this.f34850a.putString(RemoteMessageConst.COLLAPSE_KEY, str);
            return this;
        }

        public Builder setData(Map<String, String> map) {
            this.f34851b.clear();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f34851b.put(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public Builder setMessageId(String str) {
            this.f34850a.putString(RemoteMessageConst.MSGID, str);
            return this;
        }

        public Builder setMessageType(String str) {
            this.f34850a.putString(RemoteMessageConst.MSGTYPE, str);
            return this;
        }

        public Builder setReceiptMode(int i10) {
            if (i10 != 1 && i10 != 0) {
                throw new IllegalArgumentException("receipt mode can only be 0 or 1.");
            }
            this.f34850a.putInt(RemoteMessageConst.RECEIPT_MODE, i10);
            return this;
        }

        public Builder setSendMode(int i10) {
            if (i10 != 0 && i10 != 1) {
                throw new IllegalArgumentException("send mode can only be 0 or 1.");
            }
            this.f34850a.putInt(RemoteMessageConst.SEND_MODE, i10);
            return this;
        }

        public Builder setTtl(int i10) {
            if (i10 < 1 || i10 > 1296000) {
                throw new IllegalArgumentException("ttl must be greater than or equal to 1 and less than or equal to 1296000");
            }
            this.f34850a.putInt(RemoteMessageConst.TTL, i10);
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MessagePriority {
    }

    public static class Notification implements Serializable {

        /* renamed from: A, reason: collision with root package name */
        private final long[] f34852A;

        /* renamed from: B, reason: collision with root package name */
        private final String f34853B;

        /* renamed from: a, reason: collision with root package name */
        private final String f34854a;

        /* renamed from: b, reason: collision with root package name */
        private final String f34855b;

        /* renamed from: c, reason: collision with root package name */
        private final String[] f34856c;

        /* renamed from: d, reason: collision with root package name */
        private final String f34857d;

        /* renamed from: e, reason: collision with root package name */
        private final String f34858e;

        /* renamed from: f, reason: collision with root package name */
        private final String[] f34859f;

        /* renamed from: g, reason: collision with root package name */
        private final String f34860g;

        /* renamed from: h, reason: collision with root package name */
        private final String f34861h;

        /* renamed from: i, reason: collision with root package name */
        private final String f34862i;

        /* renamed from: j, reason: collision with root package name */
        private final String f34863j;

        /* renamed from: k, reason: collision with root package name */
        private final String f34864k;

        /* renamed from: l, reason: collision with root package name */
        private final String f34865l;
        private final String m;
        private final Uri n;

        /* renamed from: o, reason: collision with root package name */
        private final int f34866o;

        /* renamed from: p, reason: collision with root package name */
        private final String f34867p;

        /* renamed from: q, reason: collision with root package name */
        private final int f34868q;

        /* renamed from: r, reason: collision with root package name */
        private final int f34869r;

        /* renamed from: s, reason: collision with root package name */
        private final int f34870s;

        /* renamed from: t, reason: collision with root package name */
        private final int[] f34871t;
        private final String u;

        /* renamed from: v, reason: collision with root package name */
        private final int f34872v;

        /* renamed from: w, reason: collision with root package name */
        private final String f34873w;

        /* renamed from: x, reason: collision with root package name */
        private final int f34874x;

        /* renamed from: y, reason: collision with root package name */
        private final String f34875y;

        /* renamed from: z, reason: collision with root package name */
        private final String f34876z;

        public /* synthetic */ Notification(Bundle bundle, a aVar) {
            this(bundle);
        }

        private Integer a(String str) {
            if (str == null) {
                return null;
            }
            try {
                return Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                HMSLog.w("RemoteMessage", "NumberFormatException: get " + str + " failed.");
                return null;
            }
        }

        public Integer getBadgeNumber() {
            return a(this.f34873w);
        }

        public String getBody() {
            return this.f34857d;
        }

        public String[] getBodyLocalizationArgs() {
            String[] strArr = this.f34859f;
            return strArr == null ? new String[0] : (String[]) strArr.clone();
        }

        public String getBodyLocalizationKey() {
            return this.f34858e;
        }

        public String getChannelId() {
            return this.m;
        }

        public String getClickAction() {
            return this.f34864k;
        }

        public String getColor() {
            return this.f34863j;
        }

        public String getIcon() {
            return this.f34860g;
        }

        public Uri getImageUrl() {
            String str = this.f34867p;
            if (str == null) {
                return null;
            }
            return Uri.parse(str);
        }

        public Integer getImportance() {
            return a(this.f34875y);
        }

        public String getIntentUri() {
            return this.f34865l;
        }

        public int[] getLightSettings() {
            int[] iArr = this.f34871t;
            return iArr == null ? new int[0] : (int[]) iArr.clone();
        }

        public Uri getLink() {
            return this.n;
        }

        public int getNotifyId() {
            return this.f34866o;
        }

        public String getSound() {
            return this.f34861h;
        }

        public String getTag() {
            return this.f34862i;
        }

        public String getTicker() {
            return this.f34876z;
        }

        public String getTitle() {
            return this.f34854a;
        }

        public String[] getTitleLocalizationArgs() {
            String[] strArr = this.f34856c;
            return strArr == null ? new String[0] : (String[]) strArr.clone();
        }

        public String getTitleLocalizationKey() {
            return this.f34855b;
        }

        public long[] getVibrateConfig() {
            long[] jArr = this.f34852A;
            return jArr == null ? new long[0] : (long[]) jArr.clone();
        }

        public Integer getVisibility() {
            return a(this.f34853B);
        }

        public Long getWhen() {
            if (TextUtils.isEmpty(this.u)) {
                return null;
            }
            try {
                return Long.valueOf(DateUtil.parseUtcToMillisecond(this.u));
            } catch (StringIndexOutOfBoundsException unused) {
                HMSLog.w("RemoteMessage", "StringIndexOutOfBoundsException: parse when failed.");
                return null;
            } catch (ParseException unused2) {
                HMSLog.w("RemoteMessage", "ParseException: parse when failed.");
                return null;
            }
        }

        public boolean isAutoCancel() {
            return this.f34874x == 1;
        }

        public boolean isDefaultLight() {
            return this.f34868q == 1;
        }

        public boolean isDefaultSound() {
            return this.f34869r == 1;
        }

        public boolean isDefaultVibrate() {
            return this.f34870s == 1;
        }

        public boolean isLocalOnly() {
            return this.f34872v == 1;
        }

        private Notification(Bundle bundle) {
            this.f34854a = bundle.getString(RemoteMessageConst.Notification.NOTIFY_TITLE);
            this.f34857d = bundle.getString(RemoteMessageConst.Notification.CONTENT);
            this.f34855b = bundle.getString(RemoteMessageConst.Notification.TITLE_LOC_KEY);
            this.f34858e = bundle.getString(RemoteMessageConst.Notification.BODY_LOC_KEY);
            this.f34856c = bundle.getStringArray(RemoteMessageConst.Notification.TITLE_LOC_ARGS);
            this.f34859f = bundle.getStringArray(RemoteMessageConst.Notification.BODY_LOC_ARGS);
            this.f34860g = bundle.getString("icon");
            this.f34863j = bundle.getString("color");
            this.f34861h = bundle.getString(RemoteMessageConst.Notification.SOUND);
            this.f34862i = bundle.getString("tag");
            this.m = bundle.getString(RemoteMessageConst.Notification.CHANNEL_ID);
            this.f34864k = bundle.getString(RemoteMessageConst.Notification.CLICK_ACTION);
            this.f34865l = bundle.getString(RemoteMessageConst.Notification.INTENT_URI);
            this.f34866o = bundle.getInt(RemoteMessageConst.Notification.NOTIFY_ID);
            String string = bundle.getString("url");
            this.n = !TextUtils.isEmpty(string) ? Uri.parse(string) : null;
            this.f34867p = bundle.getString(RemoteMessageConst.Notification.NOTIFY_ICON);
            this.f34868q = bundle.getInt(RemoteMessageConst.Notification.DEFAULT_LIGHT_SETTINGS);
            this.f34869r = bundle.getInt(RemoteMessageConst.Notification.DEFAULT_SOUND);
            this.f34870s = bundle.getInt(RemoteMessageConst.Notification.DEFAULT_VIBRATE_TIMINGS);
            this.f34871t = bundle.getIntArray(RemoteMessageConst.Notification.LIGHT_SETTINGS);
            this.u = bundle.getString(RemoteMessageConst.Notification.WHEN);
            this.f34872v = bundle.getInt(RemoteMessageConst.Notification.LOCAL_ONLY);
            this.f34873w = bundle.getString(RemoteMessageConst.Notification.BADGE_SET_NUM, null);
            this.f34874x = bundle.getInt(RemoteMessageConst.Notification.AUTO_CANCEL);
            this.f34875y = bundle.getString(RemoteMessageConst.Notification.PRIORITY, null);
            this.f34876z = bundle.getString(RemoteMessageConst.Notification.TICKER);
            this.f34852A = bundle.getLongArray(RemoteMessageConst.Notification.VIBRATE_TIMINGS);
            this.f34853B = bundle.getString(RemoteMessageConst.Notification.VISIBILITY, null);
        }
    }

    public class a implements Parcelable.Creator<RemoteMessage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RemoteMessage createFromParcel(Parcel parcel) {
            return new RemoteMessage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RemoteMessage[] newArray(int i10) {
            return new RemoteMessage[i10];
        }
    }

    static {
        String[] strArr = new String[0];
        f34840c = strArr;
        int[] iArr = new int[0];
        f34841d = iArr;
        long[] jArr = new long[0];
        f34842e = jArr;
        HashMap<String, Object> hashMap = new HashMap<>(8);
        f34843f = hashMap;
        hashMap.put(RemoteMessageConst.FROM, "");
        hashMap.put(RemoteMessageConst.COLLAPSE_KEY, "");
        hashMap.put(RemoteMessageConst.SEND_TIME, "");
        hashMap.put(RemoteMessageConst.TTL, Integer.valueOf(RemoteMessageConst.DEFAULT_TTL));
        hashMap.put(RemoteMessageConst.URGENCY, 2);
        hashMap.put(RemoteMessageConst.ORI_URGENCY, 2);
        hashMap.put(RemoteMessageConst.SEND_MODE, 0);
        hashMap.put(RemoteMessageConst.RECEIPT_MODE, 0);
        HashMap<String, Object> hashMap2 = new HashMap<>(8);
        f34844g = hashMap2;
        hashMap2.put(RemoteMessageConst.Notification.TITLE_LOC_KEY, "");
        hashMap2.put(RemoteMessageConst.Notification.BODY_LOC_KEY, "");
        hashMap2.put(RemoteMessageConst.Notification.NOTIFY_ICON, "");
        hashMap2.put(RemoteMessageConst.Notification.TITLE_LOC_ARGS, strArr);
        hashMap2.put(RemoteMessageConst.Notification.BODY_LOC_ARGS, strArr);
        hashMap2.put(RemoteMessageConst.Notification.TICKER, "");
        hashMap2.put(RemoteMessageConst.Notification.NOTIFY_TITLE, "");
        hashMap2.put(RemoteMessageConst.Notification.CONTENT, "");
        HashMap<String, Object> hashMap3 = new HashMap<>(8);
        f34845h = hashMap3;
        hashMap3.put("icon", "");
        hashMap3.put("color", "");
        hashMap3.put(RemoteMessageConst.Notification.SOUND, "");
        hashMap3.put(RemoteMessageConst.Notification.DEFAULT_LIGHT_SETTINGS, 1);
        hashMap3.put(RemoteMessageConst.Notification.LIGHT_SETTINGS, iArr);
        hashMap3.put(RemoteMessageConst.Notification.DEFAULT_SOUND, 1);
        hashMap3.put(RemoteMessageConst.Notification.DEFAULT_VIBRATE_TIMINGS, 1);
        hashMap3.put(RemoteMessageConst.Notification.VIBRATE_TIMINGS, jArr);
        HashMap<String, Object> hashMap4 = new HashMap<>(8);
        f34846i = hashMap4;
        hashMap4.put("tag", "");
        hashMap4.put(RemoteMessageConst.Notification.WHEN, "");
        hashMap4.put(RemoteMessageConst.Notification.LOCAL_ONLY, 1);
        hashMap4.put(RemoteMessageConst.Notification.BADGE_SET_NUM, "");
        hashMap4.put(RemoteMessageConst.Notification.PRIORITY, "");
        hashMap4.put(RemoteMessageConst.Notification.AUTO_CANCEL, 1);
        hashMap4.put(RemoteMessageConst.Notification.VISIBILITY, "");
        hashMap4.put(RemoteMessageConst.Notification.CHANNEL_ID, "");
        HashMap<String, Object> hashMap5 = new HashMap<>(3);
        f34847j = hashMap5;
        hashMap5.put(RemoteMessageConst.Notification.CLICK_ACTION, "");
        hashMap5.put(RemoteMessageConst.Notification.INTENT_URI, "");
        hashMap5.put("url", "");
        CREATOR = new a();
    }

    public RemoteMessage(Bundle bundle) {
        this.f34848a = a(bundle);
    }

    private Bundle a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        JSONObject b7 = b(bundle);
        JSONObject a2 = a(b7);
        String string = JsonUtil.getString(a2, "data", null);
        bundle2.putString(RemoteMessageConst.ANALYTIC_INFO, JsonUtil.getString(a2, RemoteMessageConst.ANALYTIC_INFO, null));
        bundle2.putString(RemoteMessageConst.DEVICE_TOKEN, bundle.getString(RemoteMessageConst.DEVICE_TOKEN));
        JSONObject d7 = d(a2);
        JSONObject b8 = b(d7);
        JSONObject c2 = c(d7);
        if (bundle.getInt(RemoteMessageConst.INPUT_TYPE) == 1 && c.a(a2, d7, string)) {
            bundle2.putString("data", com.huawei.hms.push.a.a(bundle.getByteArray(RemoteMessageConst.MSGBODY)));
            return bundle2;
        }
        String string2 = bundle.getString(RemoteMessageConst.TO);
        String string3 = bundle.getString(RemoteMessageConst.MSGTYPE);
        String string4 = JsonUtil.getString(a2, RemoteMessageConst.MSGID, null);
        bundle2.putString(RemoteMessageConst.TO, string2);
        bundle2.putString("data", string);
        bundle2.putString(RemoteMessageConst.MSGID, string4);
        bundle2.putString(RemoteMessageConst.MSGTYPE, string3);
        JsonUtil.transferJsonObjectToBundle(b7, bundle2, f34843f);
        bundle2.putBundle(RemoteMessageConst.NOTIFICATION, a(b7, a2, d7, b8, c2));
        return bundle2;
    }

    private static JSONObject b(Bundle bundle) {
        try {
            return new JSONObject(com.huawei.hms.push.a.a(bundle.getByteArray(RemoteMessageConst.MSGBODY)));
        } catch (JSONException unused) {
            HMSLog.w("RemoteMessage", "JSONException:parse message body failed.");
            return null;
        }
    }

    private static JSONObject c(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.PARAM);
        }
        return null;
    }

    private static JSONObject d(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.PS_CONTENT);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String getAnalyticInfo() {
        return this.f34848a.getString(RemoteMessageConst.ANALYTIC_INFO);
    }

    public Map<String, String> getAnalyticInfoMap() {
        HashMap hashMap = new HashMap();
        String string = this.f34848a.getString(RemoteMessageConst.ANALYTIC_INFO);
        if (string != null && !string.trim().isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String valueOf = String.valueOf(keys.next());
                    hashMap.put(valueOf, String.valueOf(jSONObject.get(valueOf)));
                }
            } catch (JSONException unused) {
                HMSLog.w("RemoteMessage", "JSONException: get analyticInfo from map failed.");
            }
        }
        return hashMap;
    }

    public String getCollapseKey() {
        return this.f34848a.getString(RemoteMessageConst.COLLAPSE_KEY);
    }

    public String getData() {
        return this.f34848a.getString("data");
    }

    public Map<String, String> getDataOfMap() {
        HashMap hashMap = new HashMap();
        String string = this.f34848a.getString("data");
        if (string != null && !string.trim().isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String valueOf = String.valueOf(keys.next());
                    hashMap.put(valueOf, String.valueOf(jSONObject.get(valueOf)));
                }
            } catch (JSONException unused) {
                HMSLog.w("RemoteMessage", "JSONException: get data from map failed");
            }
        }
        return hashMap;
    }

    public String getFrom() {
        return this.f34848a.getString(RemoteMessageConst.FROM);
    }

    public String getMessageId() {
        return this.f34848a.getString(RemoteMessageConst.MSGID);
    }

    public String getMessageType() {
        return this.f34848a.getString(RemoteMessageConst.MSGTYPE);
    }

    public Notification getNotification() {
        Bundle bundle = this.f34848a.getBundle(RemoteMessageConst.NOTIFICATION);
        a aVar = null;
        if (this.f34849b == null && bundle != null) {
            this.f34849b = new Notification(bundle, aVar);
        }
        if (this.f34849b == null) {
            this.f34849b = new Notification(new Bundle(), aVar);
        }
        return this.f34849b;
    }

    public int getOriginalUrgency() {
        int i10 = this.f34848a.getInt(RemoteMessageConst.ORI_URGENCY);
        if (i10 == 1 || i10 == 2) {
            return i10;
        }
        return 0;
    }

    public int getReceiptMode() {
        return this.f34848a.getInt(RemoteMessageConst.RECEIPT_MODE);
    }

    public int getSendMode() {
        return this.f34848a.getInt(RemoteMessageConst.SEND_MODE);
    }

    public long getSentTime() {
        try {
            String string = this.f34848a.getString(RemoteMessageConst.SEND_TIME);
            if (TextUtils.isEmpty(string)) {
                return 0L;
            }
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            HMSLog.w("RemoteMessage", "NumberFormatException: get sendTime error.");
            return 0L;
        }
    }

    public String getTo() {
        return this.f34848a.getString(RemoteMessageConst.TO);
    }

    public String getToken() {
        return this.f34848a.getString(RemoteMessageConst.DEVICE_TOKEN);
    }

    public int getTtl() {
        return this.f34848a.getInt(RemoteMessageConst.TTL);
    }

    public int getUrgency() {
        int i10 = this.f34848a.getInt(RemoteMessageConst.URGENCY);
        if (i10 == 1 || i10 == 2) {
            return i10;
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeBundle(this.f34848a);
        parcel.writeSerializable(this.f34849b);
    }

    public RemoteMessage(Parcel parcel) {
        this.f34848a = parcel.readBundle();
        this.f34849b = (Notification) parcel.readSerializable();
    }

    private static JSONObject b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.NOTIFY_DETAIL);
        }
        return null;
    }

    private Bundle a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5) {
        Bundle bundle = new Bundle();
        JsonUtil.transferJsonObjectToBundle(jSONObject3, bundle, f34844g);
        JsonUtil.transferJsonObjectToBundle(jSONObject4, bundle, f34845h);
        JsonUtil.transferJsonObjectToBundle(jSONObject, bundle, f34846i);
        JsonUtil.transferJsonObjectToBundle(jSONObject5, bundle, f34847j);
        bundle.putInt(RemoteMessageConst.Notification.NOTIFY_ID, JsonUtil.getInt(jSONObject2, RemoteMessageConst.Notification.NOTIFY_ID, 0));
        return bundle;
    }

    private static JSONObject a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.MSG_CONTENT);
        }
        return null;
    }
}
