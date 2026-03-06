package fr.trimatch.backend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import fr.trimatch.backend.model.GemLook;
import fr.trimatch.backend.model.BasicShapes.Circle;
import fr.trimatch.backend.model.BasicShapes.Rectangle;
import fr.trimatch.backend.model.BasicShapes.TriangleEquilateral;

@SpringBootTest
class GemLookTest {

	@Test
	public void GIVEN_emptyGemLook_WHEN_addShape_THEN_shapeAddedToGemLook() {
		GemLook gemLook = new GemLook();
		Circle circle = new Circle("Cercle", "Rouge", 5, 5, 6);;

		gemLook.addShape(circle);

		assertTrue(gemLook.getShapes().contains(circle));
	}

	@Test
	public void GIVEN_shapeInGemLook_WHEN_getShapeAmount_THEN_returnShapeAmount() {
		GemLook gemLook = new GemLook();
		Circle circle = new Circle("Cercle", "Rouge", 5, 5, 6);;

		gemLook.addShape(circle);

		assertEquals(1, gemLook.getShapesAmount());
	}

	@Test
	public void GIVEN_emptyGemLook_WHEN_addShapeWithNegativePosition_THEN_returnError() {
		GemLook gemLook = new GemLook();
		Circle circle = new Circle("Cercle", "Rouge", -10, 5, 6);

		assertThrows(IllegalArgumentException.class, () -> {
			gemLook.addShape(circle);
		});
	}

	@Test
	public void GIVEN_emptyGemLook_WHEN_addShapeWithNegativeParameter_THEN_returnError() {
		GemLook gemLook = new GemLook();

		assertThrows(IllegalArgumentException.class, () -> {
			Circle circle = new Circle("Cercle", "Rouge", 0, 5, -7);
			gemLook.addShape(circle);
		});
	}

	@Test
	public void GIVEN_shapeInGemLook_WHEN_calculateTotalArea_THEN_returnTotalArea() {
		GemLook gemLook = new GemLook();
		Circle circle = new Circle("Cercle", "Rouge", 0, 0, 6);
		Rectangle rectangle = new Rectangle("Rectangle", "Vert", 0, 0, 10, 10);
		TriangleEquilateral triangle = new TriangleEquilateral("Triangle", "Jaune", 0, 0, 5);

		gemLook.addShape(circle);
		gemLook.addShape(rectangle);
		gemLook.addShape(triangle);

		double totalArea = (Math.PI * Math.pow(6, 2)) + (10 * 10) + (5 * 5 * Math.sqrt(3)) / 4;
		;

		assertEquals(totalArea, gemLook.calculateTotalArea(), 1e-9);
	}

	@Test
	public void GIVEN_shapeInGemLook_WHEN_calculateTotalPerimeter_THEN_returnTotalPerimeter() {
		GemLook gemLook = new GemLook();
		Circle circle = new Circle("Cercle", "Rouge", 0, 0, 6);
		Rectangle rectangle = new Rectangle("Rectangle", "Vert", 0, 0, 10, 10);
		TriangleEquilateral triangle = new TriangleEquilateral("Triangle", "Jaune", 0, 0, 5);

		gemLook.addShape(circle);
		gemLook.addShape(rectangle);
		gemLook.addShape(triangle);

		double totalPerimeter = (2 * Math.PI * 6) + (2 * (10 + 10)) + (3 * 5);

		assertEquals(totalPerimeter, gemLook.calculateTotalPerimeter(), 1e-9);
	}

	@Test
	public void GIVEN_emptyGemLook_WHEN_calculateTotalArea_THEN_returnZero() {
		GemLook gemLook = new GemLook();

		double totalArea = 0;

		assertEquals(totalArea, gemLook.calculateTotalArea(), 1e-9);
	}

	@Test
	public void GIVEN_emptyGemLook_WHEN_calculateTotalPerimeter_THEN_returnZero() {
		GemLook gemLook = new GemLook();

		double totalPerimeter = 0;

		assertEquals(totalPerimeter, gemLook.calculateTotalPerimeter(), 1e-9);
	}

}
