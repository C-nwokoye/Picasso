/**
 * 
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.language.expressions.YCrCbColor;
import picasso.parser.language.expressions.RGBColor;

/**
 * 
 * @author Ethan Tai
 */
class YCrCbColorTests{

	private YCrCbColor white;
	private YCrCbColor closeToWhite;

	private YCrCbColor orange;
	private YCrCbColor closeToOrange;
	
	private RGBColor white1;

	/**
	 * @throws java.lang.Exception
	 */
	@BeforeEach
	void setUp() throws Exception {
		white = new YCrCbColor(1, 1, 1);
		closeToWhite = new YCrCbColor(.999, 1.0001, 1);
		orange = new YCrCbColor(1, 0, -1);
		closeToOrange = new YCrCbColor(1.001, -.00001, -.9999);
		white1 = new RGBColor(1, 1, 1);
		
	}

	@Test
	public void testEquals() {
		// test identity
		assertTrue(white.equals(closeToWhite));
		assertTrue(closeToWhite.equals(closeToWhite));

		// test close
		assertEquals(white, closeToWhite);
		assertEquals(closeToWhite, white);

		assertEquals(orange, closeToOrange);
		assertTrue(closeToOrange.equals(orange));

		// test not equal
		assertNotEquals(orange, white);
		assertNotEquals(closeToWhite, orange);
		assertNotEquals(white, white1);
	}

	@Test
	public void testToString() {
		assertEquals(white.toString(), "YCrCb Color: 1.0 1.0 1.0");
		assertEquals(white1.toString(), "Color: 1.0 1.0 1.0");
		assertEquals(closeToWhite.toString(), "YCrCb Color: 0.999 1.0001 1.0");
		assertEquals(orange.toString(), "YCrCb Color: 1.0 0.0 -1.0");
		assertEquals(closeToOrange.toString(), "YCrCb Color: 1.001 -1.0E-5 -0.9999");
		
		YCrCbColor a = new YCrCbColor(white1);
		assertNotEquals(a.toString(), "YCrCb Color: 1.0 1.0 1.0");
		
		RGBColor white2 = new RGBColor(a);
		assertNotEquals(white2.toString(), "YCrCb Color: 1.0 1.0 1.0");
		assertEquals(white2.toString(), "Color: 1.0 1.0 1.0");
		
	}

}
