package p200ik;

import android.os.SystemClock;
import android.util.Pair;
import com.roblox.universalapp.logging.LoggingProtocol;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import mv.AbstractC8416s;
import mv.C8397f0;
import mv.C8401h0;
import mv.C8421x;
import mv.EnumC8395e0;
import mv.InterfaceC8394e;
import mv.InterfaceC8406k;

/* JADX INFO: renamed from: ik.d0 */
/* JADX INFO: loaded from: classes2.dex */
public class C6532d0 extends AbstractC8416s {

    /* JADX INFO: renamed from: b */
    public ConcurrentLinkedQueue<Pair<String, Long>> f25290b = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: a */
    public void m27871a() {
        this.f25290b.add(new Pair<>("cacheConditionalHit", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    /* JADX INFO: renamed from: b */
    public void m27872b() {
        this.f25290b.add(new Pair<>("cacheHit", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    /* JADX INFO: renamed from: c */
    public void m27873c() {
        this.f25290b.add(new Pair<>("cacheMiss", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void callEnd(InterfaceC8394e interfaceC8394e) {
        this.f25290b.add(new Pair<>("callEnd", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void callStart(InterfaceC8394e interfaceC8394e) {
        this.f25290b.add(new Pair<>("callStart", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void connectEnd(InterfaceC8394e interfaceC8394e, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC8395e0 enumC8395e0) {
        this.f25290b.add(new Pair<>("connectEnd", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void connectStart(InterfaceC8394e interfaceC8394e, InetSocketAddress inetSocketAddress, Proxy proxy) {
        this.f25290b.add(new Pair<>("connectStart", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void connectionAcquired(InterfaceC8394e interfaceC8394e, InterfaceC8406k interfaceC8406k) {
        this.f25290b.add(new Pair<>("connectionAcquired", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void connectionReleased(InterfaceC8394e interfaceC8394e, InterfaceC8406k interfaceC8406k) {
        this.f25290b.add(new Pair<>("connectionReleased", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    /* JADX INFO: renamed from: d */
    public void m27874d() {
        this.f25290b.add(new Pair<>("cdnAkamaiResponse", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void dnsEnd(InterfaceC8394e interfaceC8394e, String str, List<InetAddress> list) {
        this.f25290b.add(new Pair<>("dnsEnd", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void dnsStart(InterfaceC8394e interfaceC8394e, String str) {
        this.f25290b.add(new Pair<>("dnsStart", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    /* JADX INFO: renamed from: e */
    public void m27875e() {
        this.f25290b.add(new Pair<>("cdnCacheHit", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    /* JADX INFO: renamed from: f */
    public void m27876f() {
        this.f25290b.add(new Pair<>("cdnCacheMiss", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    /* JADX INFO: renamed from: g */
    public void m27877g() {
        this.f25290b.add(new Pair<>("cdnCacheRefreshHit", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    /* JADX INFO: renamed from: h */
    public void m27878h() {
        this.f25290b.add(new Pair<>("cdnCloudFrontResponse", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    /* JADX INFO: renamed from: i */
    public void m27879i() {
        this.f25290b.clear();
    }

    /* JADX INFO: renamed from: j */
    public void m27880j() {
        Iterator<Pair<String, Long>> it = this.f25290b.iterator();
        while (it.hasNext()) {
            mo16125k(it.next());
        }
        m27879i();
    }

    /* JADX INFO: renamed from: k */
    public void mo16125k(Pair<String, Long> pair) {
        LoggingProtocol.m16519l((String) pair.first, (Long) pair.second);
    }

    /* JADX INFO: renamed from: l */
    public void m27881l() {
        this.f25290b.add(new Pair<>("responseBodyDictCompressed", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    /* JADX INFO: renamed from: m */
    public void m27882m() {
        this.f25290b.add(new Pair<>("responseBodyZstdCompressed", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    /* JADX INFO: renamed from: n */
    public void m27883n() {
        this.f25290b.add(new Pair<>("tlsPreWarmWaitBegin", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    /* JADX INFO: renamed from: o */
    public void m27884o() {
        this.f25290b.add(new Pair<>("tlsPreWarmWaitEnd", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void requestBodyEnd(InterfaceC8394e interfaceC8394e, long j10) {
        this.f25290b.add(new Pair<>("requestBodyEnd", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void requestBodyStart(InterfaceC8394e interfaceC8394e) {
        this.f25290b.add(new Pair<>("requestBodyStart", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void requestHeadersEnd(InterfaceC8394e interfaceC8394e, C8397f0 c8397f0) {
        this.f25290b.add(new Pair<>("requestHeadersEnd", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void requestHeadersStart(InterfaceC8394e interfaceC8394e) {
        this.f25290b.add(new Pair<>("requestHeadersStart", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void responseBodyEnd(InterfaceC8394e interfaceC8394e, long j10) {
        this.f25290b.add(new Pair<>("responseBodyEnd", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void responseBodyStart(InterfaceC8394e interfaceC8394e) {
        this.f25290b.add(new Pair<>("responseBodyStart", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void responseHeadersEnd(InterfaceC8394e interfaceC8394e, C8401h0 c8401h0) {
        this.f25290b.add(new Pair<>("responseHeadersEnd", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void responseHeadersStart(InterfaceC8394e interfaceC8394e) {
        this.f25290b.add(new Pair<>("responseHeadersStart", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void secureConnectEnd(InterfaceC8394e interfaceC8394e, C8421x c8421x) {
        this.f25290b.add(new Pair<>("secureConnectEnd", Long.valueOf(SystemClock.elapsedRealtime())));
    }

    @Override // mv.AbstractC8416s
    public void secureConnectStart(InterfaceC8394e interfaceC8394e) {
        this.f25290b.add(new Pair<>("secureConnectStart", Long.valueOf(SystemClock.elapsedRealtime())));
    }
}
