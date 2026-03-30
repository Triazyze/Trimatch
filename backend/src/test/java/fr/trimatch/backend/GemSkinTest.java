package fr.trimatch.backend;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import fr.trimatch.backend.dto.shapeDto.ShapeResponseDTO;
import fr.trimatch.backend.model.basicShapes.*;
import fr.trimatch.backend.model.skins.GemSkin;

class GemSkinTest {

	@Test
	public void GIVEN_emptyGemSkin_WHEN_addShape_THEN_shapeAddedToGemLook() {
		GemSkin gemLook = new GemSkin();
		Circle circle = new Circle("Cercle", "Rouge", 5, 5, 6);
		;

		gemLook.addShape(circle);

		assertTrue(gemLook.getShapes().contains(circle));
	}

	@Test
	public void GIVEN_shapeInGemSkin_WHEN_getShapeAmount_THEN_returnShapeAmount() {
		GemSkin gemLook = new GemSkin();
		Circle circle = new Circle("Cercle", "Rouge", 5, 5, 6);
		;

		gemLook.addShape(circle);

		assertEquals(1, gemLook.getShapesAmount());
	}

	@Test
	public void GIVEN_emptyGemSkin_WHEN_addShapeWithNegativePosition_THEN_throwIllegalArgumentException() {
		GemSkin gemLook = new GemSkin();
		Circle circle = new Circle("Cercle", "Rouge", -10, 5, 6);
		Circle circle2 = new Circle("Cercle", "Rouge", 10, -5, 6);

		assertThrows(IllegalArgumentException.class, () -> {
			gemLook.addShape(circle);
			gemLook.addShape(circle2);
		});
	}

	@Test
	public void GIVEN_negativeParameter_WHEN_addShapeWithNegativeParameter_THEN_throwIllegalArgumentException() {

		assertThrows(IllegalArgumentException.class, () -> {
			new Circle("Cercle", "Rouge", 0, 5, -7);
			new Rectangle("Rectangle", "Vert", 0, 0, -10, 10);
			new TriangleEquilateral("Triangle", "Jaune", 0, 0, -5);
		});
	}

	// Creation d'une classe juste pour le test, donc il faut implémenter les methodes de shape
	@Test
	public void GIVEN_shapeWithZeroArea_WHEN_addShape_THEN_throwIllegalArgumentException() {
		GemSkin gemLook = new GemSkin();

		Shape invalidShape = new Shape("Fake", "Gray", 0, 0) {
			@Override
			public String describeShape() {
				return "invalid";
			}

			@Override
			public double calculateShapeArea() {
				return 0;
			}

			@Override
			public double calculateShapePerimeter() {
				return 10;
			}

			@Override
			public ShapeResponseDTO buildShapeResponseDTO() {
				throw new UnsupportedOperationException("Unimplemented method 'buildShapeResponseDTO'");
			}
		};

		assertThrows(IllegalArgumentException.class, () -> {
			gemLook.addShape(invalidShape);
		});
	}

	@Test
	public void GIVEN_validGemLook_WHEN_gettingGemSkinName_THEN_returnGemSkin() {
		final String name = "Gemme de feu";
		GemSkin gemLook = new GemSkin(name);
		gemLook.setId(1);

		assertEquals("Gemme de feu", gemLook.getName());
	}

	@Test
	public void GIVEN_shapeInGemSkin_WHEN_calculateTotalArea_THEN_returnTotalArea() {
		GemSkin gemLook = new GemSkin();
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
	public void GIVEN_shapeInGemSkin_WHEN_calculateTotalPerimeter_THEN_returnTotalPerimeter() {
		GemSkin gemLook = new GemSkin();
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
	public void GIVEN_emptyGemSkin_WHEN_calculateTotalArea_THEN_returnZero() {
		GemSkin gemLook = new GemSkin();

		double totalArea = 0;

		assertEquals(totalArea, gemLook.calculateTotalArea(), 1e-9);
	}

	@Test
	public void GIVEN_emptyGemSkin_WHEN_calculateTotalPerimeter_THEN_returnZero() {
		GemSkin gemLook = new GemSkin();

		double totalPerimeter = 0;

		assertEquals(totalPerimeter, gemLook.calculateTotalPerimeter(), 1e-9);
	}

}
