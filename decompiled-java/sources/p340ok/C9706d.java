package p340ok;

import bi.C1336h;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryStandardizedField;
import p135fn.C5266c;
import p331ob.C9634ze;

/* JADX INFO: renamed from: ok.d */
/* JADX INFO: loaded from: classes2.dex */
public class C9706d {
    /* JADX INFO: renamed from: a */
    public static void m38909a(String str) {
        C5266c.m24375h(new C5266c.a("JavaAssetReadEvent", C9634ze.m38567a(new Object[]{TelemetryBackend.EVENT_INGEST, TelemetryBackend.POINTS})).m24383j(2025, 10, 23).m24382i("New JavaAssetReadEvent").m24384k(C1336h.m7066a().mo7248a0()).m24377d(), new C5266c.b().mo24361b("assetPathRaw", str).mo24367h(TelemetryStandardizedField.ADD_OS_INFO).m24388l());
    }
}
