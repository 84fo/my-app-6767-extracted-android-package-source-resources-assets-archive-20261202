package com.withpersona.sdk2.inquiry.tracking.model;

import com.github.luben.zstd.BuildConfig;
import hu.C6362b;
import hu.InterfaceC6361a;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/NfcScanPhase;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "ServiceOpen", "Authentication", "ChipAuthentication", "Dg1Read", "Dg2Read", "SodRead", "Copy", "Complete", "Unknown", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public enum NfcScanPhase {
    ServiceOpen,
    Authentication,
    ChipAuthentication,
    Dg1Read,
    Dg2Read,
    SodRead,
    Copy,
    Complete,
    Unknown;

    private static final /* synthetic */ InterfaceC6361a $ENTRIES = C6362b.m27375a(values());

    @NotNull
    public static InterfaceC6361a<NfcScanPhase> getEntries() {
        return $ENTRIES;
    }
}
