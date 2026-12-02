package com.withpersona.sdk2.inquiry.p056ui.network;

import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p634zt.C13944l;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.ui.network.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", BuildConfig.FLAVOR, "a", "(Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;)Ljava/lang/Object;", "ui_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3427a {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Object m18247a(@NotNull ComponentParam componentParam) {
        Intrinsics.checkNotNullParameter(componentParam, "<this>");
        if (componentParam instanceof ComponentParam.C3413a) {
            ComponentParam.C3413a c3413a = (ComponentParam.C3413a) componentParam;
            return C7211k0.m30120m(C13951s.m52708a("street_1", c3413a.getStreet1()), C13951s.m52708a("street_2", c3413a.getStreet2()), C13951s.m52708a("city", c3413a.getCity()), C13951s.m52708a("subdivision", c3413a.getSubdivision()), C13951s.m52708a("postal_code", c3413a.getPostalCode()));
        }
        if (componentParam instanceof ComponentParam.C3416d) {
            return ((ComponentParam.C3416d) componentParam).getValue();
        }
        if (componentParam instanceof ComponentParam.C3417e) {
            return ((ComponentParam.C3417e) componentParam).m18166a();
        }
        if (componentParam instanceof ComponentParam.C3414b) {
            return Boolean.valueOf(((ComponentParam.C3414b) componentParam).getValue());
        }
        if (componentParam instanceof ComponentParam.C3415c) {
            return ((ComponentParam.C3415c) componentParam).getValue();
        }
        if (componentParam instanceof ComponentParam.C3418f) {
            String signatureImageString = ((ComponentParam.C3418f) componentParam).getSignatureImageString();
            return signatureImageString == null ? BuildConfig.FLAVOR : signatureImageString;
        }
        if (componentParam instanceof ComponentParam.C3420h) {
            ComponentParam.C3420h c3420h = (ComponentParam.C3420h) componentParam;
            return C7211k0.m30120m(C13951s.m52708a("caFlag", c3420h.getChipAuthenticationStatus()), C13951s.m52708a("dg1", c3420h.getDg1()), C13951s.m52708a("dg2", c3420h.getDg2()), C13951s.m52708a("sod", c3420h.getSod()));
        }
        if (componentParam instanceof ComponentParam.C3422j) {
            return ((ComponentParam.C3422j) componentParam).m18187a();
        }
        if (componentParam instanceof ComponentParam.C3421i) {
            ComponentParam.C3421i c3421i = (ComponentParam.C3421i) componentParam;
            return C7211k0.m30120m(C13951s.m52708a("idb_country", c3421i.getCountry()), C13951s.m52708a("idb_type", c3421i.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String()), C13951s.m52708a("idb_value", c3421i.getValue()));
        }
        if (componentParam instanceof ComponentParam.C3423k) {
            ComponentParam.C3423k c3423k = (ComponentParam.C3423k) componentParam;
            return C7211k0.m30120m(C13951s.m52708a("code", c3423k.getCode()), C13951s.m52708a("error", C7211k0.m30120m(C13951s.m52708a("name", c3423k.getErrorName()), C13951s.m52708a("message", c3423k.getErrorMessage()))));
        }
        if (!(componentParam instanceof ComponentParam.C3419g)) {
            throw new C13944l();
        }
        List<Uri> listM18173f = ((ComponentParam.C3419g) componentParam).m18173f();
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM18173f, 10));
        for (Uri uri : listM18173f) {
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment == null) {
                lastPathSegment = uri.toString();
                Intrinsics.checkNotNullExpressionValue(lastPathSegment, "toString(...)");
            }
            arrayList.add(lastPathSegment);
        }
        return arrayList;
    }
}
