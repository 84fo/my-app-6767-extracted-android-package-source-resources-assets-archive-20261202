package com.withpersona.sdk2.inquiry.p056ui.network;

import android.content.ContentResolver;
import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import hn.InterfaceC6235i;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lu.C7712b;
import lu.C7713c;
import mv.AbstractC8399g0;
import mv.C8389b0;
import mv.C8391c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p113eq.EnumC4448a;
import p397qr.InterfaceC10529x5;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0005\u0016\u0017\u0018\u0019\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u001a"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Data;", "data", "Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Meta;", "meta", "<init>", "(Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Data;Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Meta;)V", BuildConfig.FLAVOR, "inquiryId", "Landroid/content/ContentResolver;", "contentResolver", BuildConfig.FLAVOR, "Lmv/c0$c;", "c", "(Ljava/lang/String;Landroid/content/ContentResolver;)Ljava/util/List;", "a", "Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Data;", "()Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Data;", "b", "Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Meta;", "()Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Meta;", "Data", "Attributes", "Meta", "FieldMapping", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
@InterfaceC6235i(generateAdapter = true)
public final class TransitionInquiryRequest {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Data data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Meta meta;

    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007R%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Attributes;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "componentParams", "<init>", "(Ljava/util/Map;)V", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6235i(generateAdapter = true)
    public static final class Attributes {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        public final Map<String, ComponentParam> componentParams;

        /* JADX WARN: Multi-variable type inference failed */
        public Attributes(@Nullable Map<String, ? extends ComponentParam> map) {
            this.componentParams = map;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final Map<String, ComponentParam> m18228a() {
            return this.componentParams;
        }
    }

    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Data;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Attributes;", "attributes", "<init>", "(Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Attributes;)V", "a", "Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Attributes;", "()Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Attributes;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6235i(generateAdapter = true)
    public static final class Data {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Attributes attributes;

        public Data(@NotNull Attributes attributes) {
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            this.attributes = attributes;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Attributes getAttributes() {
            return this.attributes;
        }
    }

    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$FieldMapping;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "sourceFieldName", "destinationFieldName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6235i(generateAdapter = true)
    public static final class FieldMapping {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String sourceFieldName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String destinationFieldName;

        public FieldMapping(@NotNull String sourceFieldName, @NotNull String destinationFieldName) {
            Intrinsics.checkNotNullParameter(sourceFieldName, "sourceFieldName");
            Intrinsics.checkNotNullParameter(destinationFieldName, "destinationFieldName");
            this.sourceFieldName = sourceFieldName;
            this.destinationFieldName = destinationFieldName;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDestinationFieldName() {
            return this.destinationFieldName;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSourceFieldName() {
            return this.sourceFieldName;
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.ui.network.TransitionInquiryRequest$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lqr/x5;", "fromComponent", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "componentParams", "fromStep", "shareToken", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$FieldMapping;", "fieldMappings", "Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest;", "a", "(Lqr/x5;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final TransitionInquiryRequest m18236a(@NotNull InterfaceC10529x5 fromComponent, @NotNull Map<String, ? extends ComponentParam> componentParams, @NotNull String fromStep, @Nullable String shareToken, @NotNull List<FieldMapping> fieldMappings) {
            Intrinsics.checkNotNullParameter(fromComponent, "fromComponent");
            Intrinsics.checkNotNullParameter(componentParams, "componentParams");
            Intrinsics.checkNotNullParameter(fromStep, "fromStep");
            Intrinsics.checkNotNullParameter(fieldMappings, "fieldMappings");
            Data data = new Data(new Attributes(componentParams));
            String name = fromComponent.getName();
            if (shareToken == null || shareToken.length() <= 0) {
                shareToken = null;
            }
            if (fieldMappings.isEmpty()) {
                fieldMappings = null;
            }
            return new TransitionInquiryRequest(data, new Meta(name, fromStep, shareToken, fieldMappings));
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.ui.network.TransitionInquiryRequest$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class C3426b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14966a;

        static {
            int[] iArr = new int[EnumC4448a.values().length];
            try {
                iArr[EnumC4448a.NotRequested.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4448a.NotSupported.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4448a.Failed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC4448a.Success.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14966a = iArr;
        }
    }

    public TransitionInquiryRequest(@NotNull Data data, @NotNull Meta meta) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(meta, "meta");
        this.data = data;
        this.meta = meta;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Data getData() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Meta getMeta() {
        return this.meta;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x04aa  */
    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<C8391c0.c> m18227c(@NotNull String inquiryId, @Nullable ContentResolver contentResolver) throws FileNotFoundException {
        String str;
        byte[] bArrM31848c;
        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
        ArrayList arrayList = new ArrayList();
        C8391c0.c.Companion companion = C8391c0.c.INSTANCE;
        arrayList.add(companion.m34241b("data[id]", inquiryId));
        arrayList.add(companion.m34241b("data[type]", "inquiry"));
        arrayList.add(companion.m34241b("meta[fromComponent]", this.meta.getFromComponent()));
        arrayList.add(companion.m34241b("meta[fromStep]", this.meta.getFromStep()));
        String shareToken = this.meta.getShareToken();
        if (shareToken != null) {
            arrayList.add(companion.m34241b("meta[shareToken]", shareToken));
        }
        List<FieldMapping> listM18232a = this.meta.m18232a();
        if (listM18232a != null) {
            int i10 = 0;
            for (Object obj : listM18232a) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C7220p.m30224t();
                }
                FieldMapping fieldMapping = (FieldMapping) obj;
                C8391c0.c.Companion companion2 = C8391c0.c.INSTANCE;
                arrayList.add(companion2.m34241b("meta[fieldMappings][" + i10 + "][sourceFieldName]", fieldMapping.getSourceFieldName()));
                arrayList.add(companion2.m34241b("meta[fieldMappings][" + i10 + "][destinationFieldName]", fieldMapping.getDestinationFieldName()));
                i10 = i11;
            }
        }
        Map<String, ComponentParam> mapM18228a = this.data.getAttributes().m18228a();
        if (mapM18228a != null) {
            for (Map.Entry<String, ComponentParam> entry : mapM18228a.entrySet()) {
                String key = entry.getKey();
                ComponentParam value = entry.getValue();
                String str2 = "data[attributes][componentParams][" + key + "]";
                if (value instanceof ComponentParam.C3416d) {
                    arrayList.add(C8391c0.c.INSTANCE.m34241b(str2, ((ComponentParam.C3416d) value).getValue()));
                } else {
                    boolean z10 = value instanceof ComponentParam.C3417e;
                    String str3 = BuildConfig.FLAVOR;
                    if (z10) {
                        ComponentParam.C3417e c3417e = (ComponentParam.C3417e) value;
                        if (c3417e.m18166a().isEmpty()) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[]", BuildConfig.FLAVOR));
                        } else {
                            for (String str4 : c3417e.m18166a()) {
                                arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[]", str4));
                            }
                        }
                    } else if (value instanceof ComponentParam.C3414b) {
                        arrayList.add(C8391c0.c.INSTANCE.m34241b(str2, String.valueOf(((ComponentParam.C3414b) value).getValue())));
                    } else if (value instanceof ComponentParam.C3415c) {
                        arrayList.add(C8391c0.c.INSTANCE.m34241b(str2, ((ComponentParam.C3415c) value).getValue().toString()));
                    } else if (value instanceof ComponentParam.C3413a) {
                        ComponentParam.C3413a c3413a = (ComponentParam.C3413a) value;
                        String street1 = c3413a.getStreet1();
                        if (street1 != null) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[street_1]", street1));
                        }
                        String street2 = c3413a.getStreet2();
                        if (street2 != null) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[street_2]", street2));
                        }
                        String city = c3413a.getCity();
                        if (city != null) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[city]", city));
                        }
                        String subdivision = c3413a.getSubdivision();
                        if (subdivision != null) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[subdivision]", subdivision));
                        }
                        String postalCode = c3413a.getPostalCode();
                        if (postalCode != null) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[postal_code]", postalCode));
                        }
                    } else if (value instanceof ComponentParam.C3418f) {
                        String signatureImageString = ((ComponentParam.C3418f) value).getSignatureImageString();
                        if (signatureImageString != null) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2, signatureImageString));
                        }
                    } else if (value instanceof ComponentParam.C3420h) {
                        ComponentParam.C3420h c3420h = (ComponentParam.C3420h) value;
                        EnumC4448a chipAuthenticationStatus = c3420h.getChipAuthenticationStatus();
                        if (chipAuthenticationStatus != null) {
                            int i12 = C3426b.f14966a[chipAuthenticationStatus.ordinal()];
                            if (i12 == 1) {
                                str = "notRequested";
                            } else if (i12 == 2) {
                                str = "notSupported";
                            } else if (i12 == 3) {
                                str = "failed";
                            } else {
                                if (i12 != 4) {
                                    throw new C13944l();
                                }
                                str = "success";
                            }
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[caFlag]", str));
                        }
                        String dg1 = c3420h.getDg1();
                        if (dg1 != null) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[dg1]", dg1));
                        }
                        String dg2 = c3420h.getDg2();
                        if (dg2 != null) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[dg2]", dg2));
                        }
                        String sod = c3420h.getSod();
                        if (sod != null) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[sod]", sod));
                        }
                    } else if (value instanceof ComponentParam.C3422j) {
                        Map<String, String> mapM18187a = ((ComponentParam.C3422j) value).m18187a();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, String> entry2 : mapM18187a.entrySet()) {
                            if (entry2.getValue().length() > 0) {
                                linkedHashMap.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        for (Map.Entry entry3 : C7209j0.m30115i(linkedHashMap).entrySet()) {
                            String str5 = (String) entry3.getKey();
                            String str6 = (String) entry3.getValue();
                            Intrinsics.checkNotNull(str6);
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[" + str5 + "]", str6));
                        }
                    } else if (value instanceof ComponentParam.C3421i) {
                        ComponentParam.C3421i c3421i = (ComponentParam.C3421i) value;
                        String country = c3421i.getCountry();
                        if (country != null) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[idb_country]", country));
                        }
                        String str7 = c3421i.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String();
                        if (str7 != null) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[idb_type]", str7));
                        }
                        String value2 = c3421i.getValue();
                        if (value2 != null) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[idb_value]", value2));
                        }
                    } else if (value instanceof ComponentParam.C3423k) {
                        ComponentParam.C3423k c3423k = (ComponentParam.C3423k) value;
                        String code = c3423k.getCode();
                        if (code != null) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[code]", code));
                        }
                        String errorName = c3423k.getErrorName();
                        if (errorName != null) {
                            C8391c0.c.Companion companion3 = C8391c0.c.INSTANCE;
                            arrayList.add(companion3.m34241b(str2 + "[error][name]", errorName));
                            String str8 = str2 + "[error][message]";
                            String errorMessage = c3423k.getErrorMessage();
                            if (errorMessage != null) {
                                str3 = errorMessage;
                            }
                            arrayList.add(companion3.m34241b(str8, str3));
                        }
                    } else {
                        if (!(value instanceof ComponentParam.C3419g)) {
                            throw new C13944l();
                        }
                        ComponentParam.C3419g c3419g = (ComponentParam.C3419g) value;
                        if (!c3419g.m18173f().isEmpty() && contentResolver != null) {
                            for (Uri uri : c3419g.m18173f()) {
                                String type = contentResolver.getType(uri);
                                if (type == null) {
                                    type = "application/octet-stream";
                                }
                                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                                if (inputStreamOpenInputStream != null) {
                                    try {
                                        bArrM31848c = C7712b.m31848c(inputStreamOpenInputStream);
                                        C7713c.m31849a(inputStreamOpenInputStream, null);
                                        if (bArrM31848c == null) {
                                            bArrM31848c = new byte[0];
                                        }
                                    } catch (Throwable th2) {
                                        try {
                                            throw th2;
                                        } catch (Throwable th3) {
                                            C7713c.m31849a(inputStreamOpenInputStream, th2);
                                            throw th3;
                                        }
                                    }
                                } else {
                                    bArrM31848c = new byte[0];
                                }
                                AbstractC8399g0 abstractC8399g0M34412l = AbstractC8399g0.Companion.m34412l(AbstractC8399g0.INSTANCE, bArrM31848c, C8389b0.INSTANCE.m34190b(type), 0, 0, 6, null);
                                String lastPathSegment = uri.getLastPathSegment();
                                if (lastPathSegment == null) {
                                    lastPathSegment = "file";
                                }
                                arrayList.add(C8391c0.c.INSTANCE.m34242c(str2 + "[]", lastPathSegment, abstractC8399g0M34412l));
                            }
                        } else if (c3419g.getHasPrefill()) {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2, "USE PREVIOUS FILE"));
                        } else {
                            arrayList.add(C8391c0.c.INSTANCE.m34241b(str2 + "[]", BuildConfig.FLAVOR));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$Meta;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "fromComponent", "fromStep", "shareToken", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest$FieldMapping;", "fieldMappings", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "Ljava/util/List;", "()Ljava/util/List;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6235i(generateAdapter = true)
    public static final class Meta {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String fromComponent;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String fromStep;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        public final String shareToken;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        public final List<FieldMapping> fieldMappings;

        public Meta(@NotNull String fromComponent, @NotNull String fromStep, @Nullable String str, @Nullable List<FieldMapping> list) {
            Intrinsics.checkNotNullParameter(fromComponent, "fromComponent");
            Intrinsics.checkNotNullParameter(fromStep, "fromStep");
            this.fromComponent = fromComponent;
            this.fromStep = fromStep;
            this.shareToken = str;
            this.fieldMappings = list;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final List<FieldMapping> m18232a() {
            return this.fieldMappings;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getFromComponent() {
            return this.fromComponent;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getFromStep() {
            return this.fromStep;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getShareToken() {
            return this.shareToken;
        }

        public /* synthetic */ Meta(String str, String str2, String str3, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : list);
        }
    }
}
