package com.oppwa.mobile.connect.payment;

import Cg.f;
import Rh.C;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.oppwa.mobile.connect.provider.parser.BrandsValidationResponseParser;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BrandsValidation implements Parcelable {
    public static final Parcelable.Creator<BrandsValidation> CREATOR = new a();

    /* renamed from: f, reason: collision with root package name */
    private static final String f39565f = "com.oppwa.mobile.connect.payment.BrandsValidation";

    /* renamed from: a, reason: collision with root package name */
    private final Set<String> f39566a = new LinkedHashSet();

    /* renamed from: b, reason: collision with root package name */
    private Map<String, BrandInfo> f39567b;

    /* renamed from: c, reason: collision with root package name */
    private Set<String> f39568c;

    /* renamed from: d, reason: collision with root package name */
    private Map<String, Pattern> f39569d;

    /* renamed from: e, reason: collision with root package name */
    private Map<String, Pattern> f39570e;

    public static class Filter {

        /* renamed from: a, reason: collision with root package name */
        private final Map<String, BrandInfo> f39571a;

        public Filter(Map<String, BrandInfo> map) {
            this.f39571a = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ BrandInfo a(BrandInfo brandInfo) {
            return brandInfo;
        }

        public Map<String, BrandInfo> filter(String[] strArr) {
            Stream of2 = Stream.of((Object[]) strArr);
            Map<String, BrandInfo> map = this.f39571a;
            Objects.requireNonNull(map);
            return (Map) of2.map(new c(0, map)).filter(new Cg.a(4)).collect(Collectors.toMap(new Ag.a(25), new Ag.a(26), new d(), new Ag.c(27)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ BrandInfo a(BrandInfo brandInfo, BrandInfo brandInfo2) {
            throw new IllegalStateException("Unexpected merge conflict");
        }
    }

    public class a implements Parcelable.Creator<BrandsValidation> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BrandsValidation createFromParcel(Parcel parcel) {
            return new BrandsValidation(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BrandsValidation[] newArray(int i10) {
            return new BrandsValidation[i10];
        }
    }

    public BrandsValidation(Map<String, BrandInfo> map) {
        new LinkedHashMap();
        this.f39567b = map;
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Pattern a(String str, Map map) {
        return (Pattern) map.get(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Pattern b(String str, Map map) {
        return (Pattern) map.get(str);
    }

    @Deprecated
    public static BrandsValidation createFromJson(JSONObject jSONObject, String[] strArr) throws JSONException {
        try {
            return new BrandsValidation(new Filter(new BrandsValidationResponseParser().parse(jSONObject.toString())).filter(strArr));
        } catch (Exception e10) {
            Logger.error(e10);
            throw new JSONException(e10.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Set<String> detectCardBrandsByRegex(String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : this.f39566a) {
            Pattern c2 = c(str2);
            if (c2 != null && c2.matcher(str).find()) {
                arrayList.add(str2);
            }
        }
        return new LinkedHashSet(a(arrayList));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f39567b, ((BrandsValidation) obj).f39567b);
    }

    public String[] filterOutUnconfiguredBrands(String[] strArr) {
        List asList = Arrays.asList(strArr);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f39566a) {
            if (asList.contains(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) a(arrayList).toArray(new String[0]);
    }

    public List<String> getBrandDetectionPriority() {
        if (this.f39568c != null) {
            return new ArrayList(this.f39568c);
        }
        return null;
    }

    public Map<String, BrandInfo> getBrandInfoMap() {
        return this.f39567b;
    }

    public CardBrandInfo getCardBrandInfo(String str) {
        return (CardBrandInfo) Optional.ofNullable(b(str)).map(new Ag.a(24)).orElse(new CardBrandInfo());
    }

    public Pattern getCardValidationPattern(String str) {
        return (Pattern) Optional.ofNullable(this.f39570e).map(new b(str, 1)).orElse(null);
    }

    public List<String> getDetectedCardBrands(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str3 : this.f39566a) {
            Pattern c2 = c(str3);
            if (c2 == null) {
                arrayList2.add(str3);
            } else if (c2.matcher(str).find()) {
                arrayList.add(str3);
            }
        }
        if (str2.equalsIgnoreCase("CARD")) {
            arrayList.addAll(arrayList2);
        }
        return a(arrayList);
    }

    public Bundle getLabels() {
        Bundle bundle = new Bundle();
        for (String str : this.f39567b.keySet()) {
            Optional.ofNullable(this.f39567b.get(str)).ifPresent(new f(3, bundle, str));
        }
        return bundle;
    }

    public int hashCode() {
        return Objects.hashCode(this.f39567b);
    }

    public boolean isCardBrand(String str) {
        if (str.equalsIgnoreCase("CARD")) {
            return true;
        }
        return ((Boolean) Optional.ofNullable(b(str)).map(new Ag.a(23)).orElse(Boolean.FALSE)).booleanValue();
    }

    public void setBrandDetectionPriority(List<String> list) {
        if (list != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            this.f39568c = linkedHashSet;
            linkedHashSet.addAll(list);
            this.f39568c.addAll(this.f39566a);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int size = this.f39567b.size();
        parcel.writeInt(size);
        if (size > 0) {
            for (Map.Entry<String, BrandInfo> entry : this.f39567b.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeParcelable(entry.getValue(), 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Bundle bundle, String str, BrandInfo brandInfo) {
        bundle.putString(str, brandInfo.getLabel());
    }

    private BrandInfo b(String str) {
        return this.f39567b.get(str);
    }

    private Pattern c(String str) {
        return (Pattern) Optional.ofNullable(this.f39569d).map(new b(str, 0)).orElse(null);
    }

    private List<String> a(List<String> list) {
        Set<String> set = this.f39568c;
        if (set == null || set.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.f39568c) {
            if (list.contains(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public BrandsValidation(Parcel parcel) {
        this.f39567b = new LinkedHashMap();
        int readInt = parcel.readInt();
        if (readInt > 0) {
            this.f39567b = new LinkedHashMap();
            for (int i10 = 0; i10 < readInt; i10++) {
                this.f39567b.put(parcel.readString(), (BrandInfo) parcel.readParcelable(BrandInfo.class.getClassLoader()));
            }
            a();
        }
    }

    private void a() {
        this.f39569d = new LinkedHashMap();
        this.f39570e = new LinkedHashMap();
        for (String str : this.f39567b.keySet()) {
            BrandInfo brandInfo = this.f39567b.get(str);
            if (brandInfo != null && brandInfo.isCardBrand() && brandInfo.getCardBrandInfo() != null) {
                this.f39566a.add(str);
                String detection = brandInfo.getCardBrandInfo().getDetection();
                if (detection != null && !detection.isEmpty()) {
                    this.f39569d.put(str, a(detection));
                }
                String validation = brandInfo.getCardBrandInfo().getValidation();
                if (!validation.isEmpty()) {
                    this.f39570e.put(str, a(validation));
                }
            }
        }
    }

    private Pattern a(String str) {
        try {
            return Pattern.compile(str);
        } catch (PatternSyntaxException e10) {
            String str2 = f39565f;
            StringBuilder v10 = C.v("Invalid regex '", str, "' was ignored. ");
            v10.append(e10.getDescription());
            Log.w(str2, v10.toString());
            return null;
        }
    }
}
