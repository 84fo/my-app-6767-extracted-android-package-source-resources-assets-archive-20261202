package p047ce;

import android.util.Log;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: ce.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1544e0 {
    /* JADX INFO: renamed from: a */
    public static final C1562n0 m8303a(XmlPullParser xmlPullParser, C1558l0 c1558l0) {
        while (xmlPullParser.next() != 1) {
            try {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("splits")) {
                        while (xmlPullParser.next() != 3) {
                            if (xmlPullParser.getEventType() == 2) {
                                if (xmlPullParser.getName().equals("module")) {
                                    String strM8304b = m8304b("name", xmlPullParser, c1558l0);
                                    if (strM8304b != null) {
                                        while (xmlPullParser.next() != 3) {
                                            if (xmlPullParser.getEventType() == 2) {
                                                if (xmlPullParser.getName().equals("language")) {
                                                    while (xmlPullParser.next() != 3) {
                                                        if (xmlPullParser.getEventType() == 2) {
                                                            if (xmlPullParser.getName().equals("entry")) {
                                                                String strM8304b2 = m8304b("key", xmlPullParser, c1558l0);
                                                                String strM8304b3 = m8304b("split", xmlPullParser, c1558l0);
                                                                m8305c(xmlPullParser, c1558l0);
                                                                if (strM8304b2 != null && strM8304b3 != null) {
                                                                    c1558l0.m8316a(strM8304b, strM8304b2, strM8304b3);
                                                                }
                                                            } else {
                                                                m8305c(xmlPullParser, c1558l0);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    m8305c(xmlPullParser, c1558l0);
                                                }
                                            }
                                        }
                                    } else {
                                        m8305c(xmlPullParser, c1558l0);
                                    }
                                } else {
                                    m8305c(xmlPullParser, c1558l0);
                                }
                            }
                        }
                    } else {
                        m8305c(xmlPullParser, c1558l0);
                    }
                }
            } catch (IOException | IllegalStateException | XmlPullParserException e10) {
                Log.e("SplitInstall", "Error while parsing splits.xml", e10);
                return null;
            }
        }
        return c1558l0.m8317b();
    }

    /* JADX INFO: renamed from: b */
    public static final String m8304b(String str, XmlPullParser xmlPullParser, C1558l0 c1558l0) {
        for (int i10 = 0; i10 < xmlPullParser.getAttributeCount(); i10++) {
            if (xmlPullParser.getAttributeName(i10).equals(str)) {
                return xmlPullParser.getAttributeValue(i10);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final void m8305c(XmlPullParser xmlPullParser, C1558l0 c1558l0) throws XmlPullParserException, IOException {
        int i10 = 1;
        while (i10 != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }
}
