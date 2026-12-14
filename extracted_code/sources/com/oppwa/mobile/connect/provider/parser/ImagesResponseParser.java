package com.oppwa.mobile.connect.provider.parser;

import Ag.a;
import Cg.j;
import Cg.k;
import Cg.l;
import android.text.TextUtils;
import com.oppwa.mobile.connect.payment.ImageDetail;
import com.oppwa.mobile.connect.payment.ImagesRequest;
import com.oppwa.mobile.connect.provider.model.response.Image;
import com.oppwa.mobile.connect.provider.model.response.ImageType;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/* loaded from: classes4.dex */
public class ImagesResponseParser extends AbstractResponseParser<ImagesRequest, Map<String, List<Image>>> {
    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(Map.Entry<String, ImageDetail> entry) {
        return ((Boolean) Optional.ofNullable(entry.getValue()).map(new a(13)).map(new a(14)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // com.oppwa.mobile.connect.provider.parser.AbstractResponseParser
    public ImagesRequest a(Map<String, List<Image>> map) {
        return new ImagesRequest((Map<String, ImageDetail>) ((Map) map.entrySet().stream().collect(Collectors.toMap(new a(15), new l(this, 2)))).entrySet().stream().filter(new k(1, this)).collect(Collectors.toMap(new a(15), new a(8))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean b(String str) {
        return Boolean.valueOf(!TextUtils.isEmpty(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(Image image) {
        return ((ImageType) Optional.ofNullable(image).map(new a(12)).orElse(null)) == ImageType.PNG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ImageDetail a(Map.Entry<String, List<Image>> entry) {
        ImageDetail imageDetail = new ImageDetail();
        int i10 = 1;
        Optional.ofNullable(entry.getValue()).map(new l(this, i10)).ifPresent(new j(i10, imageDetail));
        return imageDetail;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(List<Image> list) {
        int i10 = 0;
        return (String) list.stream().filter(new k(i10, this)).max(Comparator.comparing(new l(this, i10))).map(new a(11)).orElse(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(Image image) {
        return ((Integer) Optional.ofNullable(image).map(new a(9)).map(new a(10)).orElse(0)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer a(String str) {
        try {
            return Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }
}
