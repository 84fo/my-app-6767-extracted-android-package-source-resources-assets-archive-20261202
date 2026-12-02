package com.withpersona.sdk2.inquiry.network.dto.government_id;

import com.github.luben.zstd.BuildConfig;
import hn.InterfaceC6235i;
import hu.C6362b;
import hu.InterfaceC6361a;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CaptureOptionNativeMobile;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "MOBILE_CAMERA", "UPLOAD", "network-inquiry_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
@InterfaceC6235i(generateAdapter = false)
public enum CaptureOptionNativeMobile {
    MOBILE_CAMERA,
    UPLOAD;

    private static final /* synthetic */ InterfaceC6361a $ENTRIES = C6362b.m27375a(values());

    @NotNull
    public static InterfaceC6361a<CaptureOptionNativeMobile> getEntries() {
        return $ENTRIES;
    }
}
