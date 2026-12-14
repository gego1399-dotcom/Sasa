package com.oppwa.mobile.connect.checkout.meta;

import A.B;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.oppwa.mobile.connect.utils.Logger;
import com.oppwa.mobile.connect.utils.ParcelUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes4.dex */
public class WpwlOptions implements Parcelable {
    public static final Parcelable.Creator<WpwlOptions> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f39361a;

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, String> f39362b;

    public class a implements Parcelable.Creator<WpwlOptions> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WpwlOptions createFromParcel(Parcel parcel) {
            return new WpwlOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WpwlOptions[] newArray(int i10) {
            return new WpwlOptions[i10];
        }
    }

    public WpwlOptions() {
        this.f39361a = new HashMap();
        this.f39362b = new HashMap();
    }

    private void a(List<String> list) {
        for (Map.Entry<String, String> entry : this.f39362b.entrySet()) {
            list.add(String.format("%s: %s", entry.getKey(), entry.getValue()));
        }
    }

    private void b(List<String> list) {
        for (Map.Entry<String, Object> entry : this.f39361a.entrySet()) {
            if (entry.getValue().getClass().isArray()) {
                list.add(a(entry.getKey(), entry.getValue()));
            } else if (entry.getValue() instanceof String) {
                list.add(c(entry.getKey(), entry.getValue()));
            } else {
                list.add(b(entry.getKey(), entry.getValue()));
            }
        }
    }

    private String c(String str, Object obj) {
        return String.format("%s: \"%s\"", str, obj);
    }

    public WpwlOptions addJSFunction(String str, String str2) {
        this.f39362b.put(str, str2);
        return this;
    }

    public WpwlOptions addValue(String str, Object obj) {
        this.f39361a.put(str, obj);
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WpwlOptions wpwlOptions = (WpwlOptions) obj;
        if (!Objects.equals(this.f39362b, wpwlOptions.f39362b) || !Objects.equals(this.f39361a.keySet(), wpwlOptions.f39361a.keySet())) {
            return false;
        }
        for (Map.Entry<String, Object> entry : this.f39361a.entrySet()) {
            if (entry.getValue().getClass().isArray()) {
                if (!Arrays.equals((Object[]) entry.getValue(), (Object[]) wpwlOptions.f39361a.get(entry.getKey()))) {
                    return false;
                }
            } else if (!Objects.equals(entry.getValue(), wpwlOptions.f39361a.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public String getJSFunction(String str) {
        return this.f39362b.get(str);
    }

    public Object getValue(String str) {
        return this.f39361a.get(str);
    }

    public String getWpwlConfigurations() {
        ArrayList arrayList = new ArrayList();
        try {
            b(arrayList);
            a(arrayList);
            return "{ \n" + TextUtils.join(",\n", arrayList) + "\n }";
        } catch (Exception e10) {
            Logger.error("WpwlOptions", "Error while processing WPWL config", e10);
            return "{}";
        }
    }

    public int hashCode() {
        return Objects.hash(this.f39361a, this.f39362b);
    }

    public String toString() {
        return getWpwlConfigurations();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeMap(this.f39361a);
        ParcelUtils.writeStringMap(parcel, this.f39362b);
    }

    private String a(String str, Object obj) {
        return j0.f.i(str, ": ", a((Object[]) obj));
    }

    public WpwlOptions(Parcel parcel) {
        HashMap hashMap = new HashMap();
        this.f39361a = hashMap;
        parcel.readMap(hashMap, getClass().getClassLoader());
        Map<String, String> readStringMap = ParcelUtils.readStringMap(parcel);
        this.f39362b = readStringMap == null ? new HashMap<>() : readStringMap;
    }

    private String b(String str, Object obj) {
        return String.format("%s: %s", str, obj);
    }

    private String a(Object[] objArr) {
        String join = TextUtils.join("\",\"", objArr);
        if (!join.isEmpty()) {
            return B.m("[\"", join, "\"]");
        }
        return "[]";
    }
}
