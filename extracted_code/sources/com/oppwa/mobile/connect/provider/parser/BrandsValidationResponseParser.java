package com.oppwa.mobile.connect.provider.parser;

import Ag.a;
import Cg.c;
import com.oppwa.mobile.connect.payment.BrandInfo;
import com.oppwa.mobile.connect.payment.CVVMode;
import com.oppwa.mobile.connect.payment.CardBrandInfo;
import com.oppwa.mobile.connect.provider.model.response.BrandValidation;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/* loaded from: classes4.dex */
public class BrandsValidationResponseParser extends AbstractResponseParser<Map<String, BrandInfo>, Map<String, BrandValidation>> {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ BrandInfo a(BrandInfo brandInfo) {
        return brandInfo;
    }

    private CardBrandInfo b(BrandValidation brandValidation) {
        final CardBrandInfo cardBrandInfo = new CardBrandInfo();
        final int i10 = 4;
        Optional.ofNullable(brandValidation.getNumber()).map(new c(this, 2)).ifPresent(new Consumer() { // from class: Cg.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        cardBrandInfo.setPattern((String) obj);
                        break;
                    case 1:
                        cardBrandInfo.setCvvLength(((Integer) obj).intValue());
                        break;
                    case 2:
                        cardBrandInfo.setExpiryDateOptional(((Boolean) obj).booleanValue());
                        break;
                    case 3:
                        cardBrandInfo.setMobilePhoneRequired(((Boolean) obj).booleanValue());
                        break;
                    case 4:
                        cardBrandInfo.setValidation((String) obj);
                        break;
                    case 5:
                        cardBrandInfo.setDetection((String) obj);
                        break;
                    default:
                        cardBrandInfo.setLuhnCheckRequired(((Boolean) obj).booleanValue());
                        break;
                }
            }
        });
        final int i11 = 5;
        Optional.ofNullable(brandValidation.getDetection()).map(new c(this, 2)).ifPresent(new Consumer() { // from class: Cg.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        cardBrandInfo.setPattern((String) obj);
                        break;
                    case 1:
                        cardBrandInfo.setCvvLength(((Integer) obj).intValue());
                        break;
                    case 2:
                        cardBrandInfo.setExpiryDateOptional(((Boolean) obj).booleanValue());
                        break;
                    case 3:
                        cardBrandInfo.setMobilePhoneRequired(((Boolean) obj).booleanValue());
                        break;
                    case 4:
                        cardBrandInfo.setValidation((String) obj);
                        break;
                    case 5:
                        cardBrandInfo.setDetection((String) obj);
                        break;
                    default:
                        cardBrandInfo.setLuhnCheckRequired(((Boolean) obj).booleanValue());
                        break;
                }
            }
        });
        final int i12 = 6;
        Optional.ofNullable(brandValidation.getLuhn()).ifPresent(new Consumer() { // from class: Cg.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i12) {
                    case 0:
                        cardBrandInfo.setPattern((String) obj);
                        break;
                    case 1:
                        cardBrandInfo.setCvvLength(((Integer) obj).intValue());
                        break;
                    case 2:
                        cardBrandInfo.setExpiryDateOptional(((Boolean) obj).booleanValue());
                        break;
                    case 3:
                        cardBrandInfo.setMobilePhoneRequired(((Boolean) obj).booleanValue());
                        break;
                    case 4:
                        cardBrandInfo.setValidation((String) obj);
                        break;
                    case 5:
                        cardBrandInfo.setDetection((String) obj);
                        break;
                    default:
                        cardBrandInfo.setLuhnCheckRequired(((Boolean) obj).booleanValue());
                        break;
                }
            }
        });
        final int i13 = 0;
        Optional.ofNullable(brandValidation.getPattern()).map(new c(this, i13)).ifPresent(new Consumer() { // from class: Cg.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i13) {
                    case 0:
                        cardBrandInfo.setPattern((String) obj);
                        break;
                    case 1:
                        cardBrandInfo.setCvvLength(((Integer) obj).intValue());
                        break;
                    case 2:
                        cardBrandInfo.setExpiryDateOptional(((Boolean) obj).booleanValue());
                        break;
                    case 3:
                        cardBrandInfo.setMobilePhoneRequired(((Boolean) obj).booleanValue());
                        break;
                    case 4:
                        cardBrandInfo.setValidation((String) obj);
                        break;
                    case 5:
                        cardBrandInfo.setDetection((String) obj);
                        break;
                    default:
                        cardBrandInfo.setLuhnCheckRequired(((Boolean) obj).booleanValue());
                        break;
                }
            }
        });
        final int i14 = 1;
        Optional.ofNullable(brandValidation.getCvvLength()).ifPresent(new Consumer() { // from class: Cg.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i14) {
                    case 0:
                        cardBrandInfo.setPattern((String) obj);
                        break;
                    case 1:
                        cardBrandInfo.setCvvLength(((Integer) obj).intValue());
                        break;
                    case 2:
                        cardBrandInfo.setExpiryDateOptional(((Boolean) obj).booleanValue());
                        break;
                    case 3:
                        cardBrandInfo.setMobilePhoneRequired(((Boolean) obj).booleanValue());
                        break;
                    case 4:
                        cardBrandInfo.setValidation((String) obj);
                        break;
                    case 5:
                        cardBrandInfo.setDetection((String) obj);
                        break;
                    default:
                        cardBrandInfo.setLuhnCheckRequired(((Boolean) obj).booleanValue());
                        break;
                }
            }
        });
        final int i15 = 2;
        Optional.ofNullable(brandValidation.getExpiryDate()).map(new a(4)).ifPresent(new Consumer() { // from class: Cg.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i15) {
                    case 0:
                        cardBrandInfo.setPattern((String) obj);
                        break;
                    case 1:
                        cardBrandInfo.setCvvLength(((Integer) obj).intValue());
                        break;
                    case 2:
                        cardBrandInfo.setExpiryDateOptional(((Boolean) obj).booleanValue());
                        break;
                    case 3:
                        cardBrandInfo.setMobilePhoneRequired(((Boolean) obj).booleanValue());
                        break;
                    case 4:
                        cardBrandInfo.setValidation((String) obj);
                        break;
                    case 5:
                        cardBrandInfo.setDetection((String) obj);
                        break;
                    default:
                        cardBrandInfo.setLuhnCheckRequired(((Boolean) obj).booleanValue());
                        break;
                }
            }
        });
        final int i16 = 3;
        Optional.ofNullable(brandValidation.getMobilePhone()).ifPresent(new Consumer() { // from class: Cg.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i16) {
                    case 0:
                        cardBrandInfo.setPattern((String) obj);
                        break;
                    case 1:
                        cardBrandInfo.setCvvLength(((Integer) obj).intValue());
                        break;
                    case 2:
                        cardBrandInfo.setExpiryDateOptional(((Boolean) obj).booleanValue());
                        break;
                    case 3:
                        cardBrandInfo.setMobilePhoneRequired(((Boolean) obj).booleanValue());
                        break;
                    case 4:
                        cardBrandInfo.setValidation((String) obj);
                        break;
                    case 5:
                        cardBrandInfo.setDetection((String) obj);
                        break;
                    default:
                        cardBrandInfo.setLuhnCheckRequired(((Boolean) obj).booleanValue());
                        break;
                }
            }
        });
        Optional ofNullable = Optional.ofNullable(brandValidation.getNoCvv());
        Optional ofNullable2 = Optional.ofNullable(brandValidation.getOptionalCvv());
        if (ofNullable.isPresent() && ((Boolean) ofNullable.get()).booleanValue()) {
            cardBrandInfo.setCvvMode(CVVMode.NONE);
            return cardBrandInfo;
        }
        if (ofNullable2.isPresent() && ((Boolean) ofNullable2.get()).booleanValue()) {
            cardBrandInfo.setCvvMode(CVVMode.OPTIONAL);
            return cardBrandInfo;
        }
        cardBrandInfo.setCvvMode(CVVMode.REQUIRED);
        return cardBrandInfo;
    }

    @Override // com.oppwa.mobile.connect.provider.parser.AbstractResponseParser
    public Map<String, BrandInfo> a(Map<String, BrandValidation> map) {
        int i10 = 1;
        return (Map) map.values().stream().filter(new Cg.a(i10)).map(new c(this, i10)).filter(new Cg.a(4)).collect(Collectors.toMap(new a(25), new a(5)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BrandInfo a(BrandValidation brandValidation) {
        String brand = brandValidation.getBrand();
        String render = brandValidation.getRender();
        if (brand == null || render == null) {
            return null;
        }
        final BrandInfo brandInfo = new BrandInfo(brand, render);
        final int i10 = 0;
        Optional.ofNullable(brandValidation.getCustomView()).ifPresent(new Consumer() { // from class: Cg.e
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        brandInfo.setCustomUiRequired(((Boolean) obj).booleanValue());
                        break;
                    default:
                        brandInfo.setLabel((String) obj);
                        break;
                }
            }
        });
        final int i11 = 1;
        Optional.ofNullable(brandValidation.getLabel()).ifPresent(new Consumer() { // from class: Cg.e
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        brandInfo.setCustomUiRequired(((Boolean) obj).booleanValue());
                        break;
                    default:
                        brandInfo.setLabel((String) obj);
                        break;
                }
            }
        });
        if (brandInfo.isCardBrand()) {
            brandInfo.setCardBrandInfo(b(brandValidation));
        }
        return brandInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(Boolean bool) {
        return Boolean.valueOf(!bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        return str.replace("{", "").replace("}", "").replace("9", "#");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str) {
        return str.replace("/", "");
    }
}
