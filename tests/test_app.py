"""Tests for MQTT Explorer."""

from pytest_homeassistant_app import App, OpenPage
from pytest_homeassistant_app.basics import *  # noqa: F403


async def test_ingress(shared_app: App) -> None:
    """The page opens, but it asks for a file that MQTT Explorer doesn't have."""
    response = await shared_app.ingress.get("/")
    assert response.ok
    assert "MQTT Explorer" in response.text


async def test_works_in_a_browser(shared_app: App, open_page: OpenPage) -> None:
    """MQTT Explorer starts, but it isn't allowed to look for updates."""
    page = await open_page(shared_app.ingress, check=False)
    await page.get_by_role("button", name="Connect").first.wait_for()
