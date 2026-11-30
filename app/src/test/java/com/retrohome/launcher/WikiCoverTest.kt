package com.retrohome.launcher

import com.retrohome.launcher.data.Wiki
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class WikiCoverTest {
    private fun parse(wikitext: String) =
        Wiki.parseInfoboxImage("""{"parse":{"title":"X","wikitext":${kotlinx.serialization.json.JsonPrimitive(wikitext)}}}""")

    @Test fun plainFileName() = assertEquals("Uncharted Golden Abyss.png",
        parse("{{Infobox video game\n| title = Uncharted\n| image = Uncharted Golden Abyss.png\n| caption = x\n}}"))

    @Test fun fileLinkAndComment() = assertEquals("Trails of Cold Steel II Steam artwork.jpg",
        parse("{{Infobox video game\n| image = <!-- cover --> [[File:Trails_of_Cold_Steel_II_Steam_artwork.jpg|250px]]\n}}"))

    @Test fun russianInfobox() = assertEquals("Gravity Rush cover.jpg",
        parse("{{Компьютерная игра\n |обложка = Gravity Rush cover.jpg\n}}"))

    @Test fun emptyImage() = assertNull(parse("{{Infobox video game\n| image = \n| caption = \n}}"))

    @Test fun imageUrl() = assertEquals("https://upload.wikimedia.org/a/thumb.png",
        Wiki.parseImageUrl("""{"query":{"pages":[{"title":"File:A.png","imageinfo":[{"thumburl":"https://upload.wikimedia.org/a/thumb.png","url":"https://upload.wikimedia.org/a/A.png"}]}]}}"""))
}
