package p130fe;

import de.C3758q1;
import ee.C4190a;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: renamed from: fe.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5164d {

    /* JADX INFO: renamed from: c */
    public static final C3758q1 f20497c = new C3758q1("LocalTestingConfigParser");

    /* JADX INFO: renamed from: a */
    public final XmlPullParser f20498a;

    /* JADX INFO: renamed from: b */
    public final AbstractC5181u f20499b = AbstractC5182v.m24118c();

    public C5164d(XmlPullParser xmlPullParser) {
        this.f20498a = xmlPullParser;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5182v m24109a(File file) {
        File file2 = new File(file, "local_testing_config.xml");
        if (!file2.exists()) {
            return AbstractC5182v.f20541a;
        }
        try {
            FileReader fileReader = new FileReader(file2);
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                xmlPullParserNewPullParser.setInput(fileReader);
                final C5164d c5164d = new C5164d(xmlPullParserNewPullParser);
                c5164d.m24113e("local-testing-config", new InterfaceC5186z() { // from class: fe.y
                    @Override // p130fe.InterfaceC5186z
                    public final void zza() throws XmlPullParserException, IOException {
                        this.f20544a.m24112d();
                    }
                });
                AbstractC5182v abstractC5182vM24117e = c5164d.f20499b.m24117e();
                fileReader.close();
                return abstractC5182vM24117e;
            } catch (Throwable th2) {
                try {
                    fileReader.close();
                } catch (Throwable th3) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                    } catch (Exception unused) {
                    }
                }
                throw th2;
            }
        } catch (IOException | RuntimeException | XmlPullParserException e10) {
            f20497c.m19370e("%s can not be parsed, using default. Error: %s", "local_testing_config.xml", e10.getMessage());
            return AbstractC5182v.f20541a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m24110b(final C5164d c5164d) throws XmlPullParserException, IOException {
        for (int i10 = 0; i10 < c5164d.f20498a.getAttributeCount(); i10++) {
            if ("defaultErrorCode".equals(c5164d.f20498a.getAttributeName(i10))) {
                c5164d.f20499b.mo24105a(C4190a.m20660a(c5164d.f20498a.getAttributeValue(i10)));
            }
        }
        c5164d.m24113e("split-install-error", new InterfaceC5186z() { // from class: fe.w
            @Override // p130fe.InterfaceC5186z
            public final void zza() throws XmlPullParserException {
                C5164d.m24111c(this.f20542a);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m24111c(C5164d c5164d) throws XmlPullParserException {
        String attributeValue = null;
        String attributeValue2 = null;
        for (int i10 = 0; i10 < c5164d.f20498a.getAttributeCount(); i10++) {
            if ("module".equals(c5164d.f20498a.getAttributeName(i10))) {
                attributeValue = c5164d.f20498a.getAttributeValue(i10);
            }
            if ("errorCode".equals(c5164d.f20498a.getAttributeName(i10))) {
                attributeValue2 = c5164d.f20498a.getAttributeValue(i10);
            }
        }
        if (attributeValue == null || attributeValue2 == null) {
            throw new XmlPullParserException(String.format("'%s' element does not contain 'module'/'errorCode' attributes.", "split-install-error"), c5164d.f20498a, null);
        }
        c5164d.f20499b.mo24108d().put(attributeValue, Integer.valueOf(C4190a.m20660a(attributeValue2)));
        while (c5164d.f20498a.next() != 3) {
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m24112d() throws XmlPullParserException, IOException {
        m24113e("split-install-errors", new InterfaceC5186z() { // from class: fe.x
            @Override // p130fe.InterfaceC5186z
            public final void zza() throws XmlPullParserException, IOException {
                C5164d.m24110b(this.f20543a);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final void m24113e(String str, InterfaceC5186z interfaceC5186z) throws XmlPullParserException, IOException {
        while (true) {
            int next = this.f20498a.next();
            if (next == 3 || next == 1) {
                return;
            }
            if (this.f20498a.getEventType() == 2) {
                if (!this.f20498a.getName().equals(str)) {
                    throw new XmlPullParserException(String.format("Expected '%s' tag but found '%s'.", str, this.f20498a.getName()), this.f20498a, null);
                }
                interfaceC5186z.zza();
            }
        }
    }
}
